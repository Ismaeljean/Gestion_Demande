package tech.synelia.gestion_demande.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.exception.*;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class DocumentPdfService {

    private static final Logger log = LoggerFactory.getLogger(DocumentPdfService.class);

    @Autowired
    private DemandeRepository demandeRepository;
    @Autowired
    private ParamsUtils paramsUtils;
    @Autowired
    private FunctionalError functionalError;

    public byte[] generateDocument(Integer demandeId, Locale locale) {
        log.info("----begin generateDocument for demandeId: {}-----", demandeId);

        Demande demande = demandeRepository.findOne(demandeId, false);
        if (demande == null) {
            throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande", locale));
        }
        if (!"VALIDE".equals(demande.getStatut())) {
            throw new InvalidEntityException(functionalError.FIELD_EMPTY("la demande doit être validée avant de générer le document", locale));
        }

        TypeDocument typeDocument = demande.getTypeDocument();
        String templatePath = (typeDocument != null && typeDocument.getModelePdf() != null && !typeDocument.getModelePdf().isEmpty())
                ? typeDocument.getModelePdf() : null;

        Map<String, String> values = new LinkedHashMap<>();
        User demandeur = demande.getUser();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        values.put("numeroReference", demande.getNumeroReference());
        values.put("userNom", demandeur != null ? demandeur.getNom() : "");
        values.put("userPrenom", demandeur != null ? demandeur.getPrenom() : "");
        values.put("userEmail", demandeur != null ? demandeur.getEmail() : "");
        values.put("typeDocumentLibelle", typeDocument != null ? typeDocument.getLibelle() : "");
        values.put("dateApprouve", demande.getDateApprouve() != null ? sdf.format(demande.getDateApprouve()) : "");
        values.put("dateSoumission", demande.getDateSoumission() != null ? sdf.format(demande.getDateSoumission()) : "");

        if (demande.getValeursChamps() != null) {
            for (ValeurChamp vc : demande.getValeursChamps()) {
                if (vc.getChampFormulaire() != null && vc.getChampFormulaire().getNom() != null && !Boolean.TRUE.equals(vc.getIsDeleted())) {
                    values.put(vc.getChampFormulaire().getNom(), vc.getValeur() != null ? vc.getValeur() : "");
                }
            }
        }

        try {
            XWPFDocument document;

            if (templatePath != null && !templatePath.isEmpty()) {
                File templateFile = new File(templatePath);
                if (templateFile.exists()) {
                    log.info("Loading template from: {}", templatePath);
                    try (InputStream is = new FileInputStream(templateFile)) {
                        document = new XWPFDocument(is);
                    }
                    replacePlaceholders(document, values);
                } else {
                    log.warn("Template not found at: {}. Generating document from scratch.", templatePath);
                    document = createDefaultDocument(demande, values);
                }
            } else {
                log.info("No template configured. Generating document from scratch.");
                document = createDefaultDocument(demande, values);
            }

            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                document.write(baos);
                document.close();
                byte[] docBytes = baos.toByteArray();
                log.info("----end generateDocument: {} bytes generated-----", docBytes.length);
                return docBytes;
            }
        } catch (Exception e) {
            log.error("Erreur lors de la génération du document: {}", e.getMessage(), e);
            throw new RuntimeException("Erreur lors de la génération du document", e);
        }
    }

    public byte[] generatePdfDocument(Integer demandeId, Locale locale) {
        log.info("----begin generatePdfDocument for demandeId: {}-----", demandeId);
        byte[] docxBytes = generateDocument(demandeId, locale);
        return convertDocxToPdf(docxBytes);
    }

    private byte[] convertDocxToPdf(byte[] docxBytes) {
        Path tempDir = null;
        Path docxPath = null;
        Path pdfPath = null;
        try {
            tempDir = getLibreOfficeWorkDir();
            Files.createDirectories(tempDir);
            docxPath = tempDir.resolve("input.docx");
            Files.write(docxPath, docxBytes);

            ProcessBuilder pb = new ProcessBuilder(
                "libreoffice", "--headless", "--convert-to", "pdf",
                "--outdir", tempDir.toString(),
                docxPath.toString()
            );
            pb.redirectErrorStream(true);
            Process process = pb.start();
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new RuntimeException("LibreOffice conversion failed with exit code: " + exitCode);
            }

            pdfPath = tempDir.resolve("input.pdf");
            if (!Files.exists(pdfPath)) {
                throw new RuntimeException("PDF file not generated by LibreOffice");
            }

            return Files.readAllBytes(pdfPath);
        } catch (IOException | InterruptedException e) {
            log.error("Erreur conversion LibreOffice: {}", e.getMessage(), e);
            throw new RuntimeException("Erreur lors de la conversion en PDF", e);
        } finally {
            if (docxPath != null) try { Files.deleteIfExists(docxPath); } catch (IOException ignored) {}
            if (pdfPath != null) try { Files.deleteIfExists(pdfPath); } catch (IOException ignored) {}
            if (tempDir != null) try { Files.deleteIfExists(tempDir); } catch (IOException ignored) {}
        }
    }

    private Path getLibreOfficeWorkDir() throws IOException {
        String snapDir = System.getProperty("user.home") + "/snap/libreoffice/current";
        if (Files.exists(Paths.get(snapDir))) {
            return Paths.get(snapDir, "opencode-conv-" + UUID.randomUUID().toString());
        }
        return Files.createTempDirectory("docx-conversion-");
    }

    private void replacePlaceholders(XWPFDocument document, Map<String, String> values) {
        for (XWPFParagraph paragraph : document.getParagraphs()) {
            replaceInParagraph(paragraph, values);
        }
        for (XWPFTable table : document.getTables()) {
            for (XWPFTableRow row : table.getRows()) {
                for (XWPFTableCell cell : row.getTableCells()) {
                    for (XWPFParagraph paragraph : cell.getParagraphs()) {
                        replaceInParagraph(paragraph, values);
                    }
                }
            }
        }
    }

    private void replaceInParagraph(XWPFParagraph paragraph, Map<String, String> values) {
        StringBuilder fullText = new StringBuilder();
        for (XWPFRun run : paragraph.getRuns()) {
            fullText.append(run.getText(0) != null ? run.getText(0) : "");
        }
        String text = fullText.toString();
        boolean modified = false;
        for (Map.Entry<String, String> entry : values.entrySet()) {
            String placeholder = "{{" + entry.getKey() + "}}";
            if (text.contains(placeholder)) {
                text = text.replace(placeholder, entry.getValue() != null ? entry.getValue() : "");
                modified = true;
            }
        }
        if (modified) {
            for (int i = paragraph.getRuns().size() - 1; i >= 0; i--) {
                paragraph.removeRun(i);
            }
            XWPFRun newRun = paragraph.createRun();
            newRun.setText(text);
        }
    }

    private XWPFDocument createDefaultDocument(Demande demande, Map<String, String> values) {
        XWPFDocument doc = new XWPFDocument();

        XWPFParagraph title = doc.createParagraph();
        title.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun titleRun = title.createRun();
        titleRun.setBold(true);
        titleRun.setFontSize(16);
        titleRun.setText(values.getOrDefault("typeDocumentLibelle", "Document officiel"));

        XWPFParagraph subtitle = doc.createParagraph();
        subtitle.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun subRun = subtitle.createRun();
        subRun.setFontSize(10);
        subRun.setColor("666666");
        subRun.setText("Document généré automatiquement");

        XWPFParagraph refPara = doc.createParagraph();
        refPara.setAlignment(ParagraphAlignment.RIGHT);
        XWPFRun refRun = refPara.createRun();
        refRun.setFontSize(10);
        refRun.setColor("666666");
        refRun.setText("Réf : " + values.getOrDefault("numeroReference", ""));

        XWPFTable infoTable = doc.createTable(4, 2);
        String[][] infoData = {
                {"Demandeur", values.getOrDefault("userPrenom", "") + " " + values.getOrDefault("userNom", "")},
                {"Email", values.getOrDefault("userEmail", "")},
                {"Date de soumission", values.getOrDefault("dateSoumission", "")},
                {"Date de validation", values.getOrDefault("dateApprouve", "")},
        };
        for (int i = 0; i < infoData.length; i++) {
            setCell(infoTable.getRow(i).getCell(0), infoData[i][0], true, 10);
            setCell(infoTable.getRow(i).getCell(1), infoData[i][1], false, 10);
        }

        int fieldCount = 0;
        for (Map.Entry<String, String> e : values.entrySet()) {
            if (!isSystemField(e.getKey())) fieldCount++;
        }

        if (fieldCount > 0) {
            XWPFParagraph sectionTitle = doc.createParagraph();
            XWPFRun sectionRun = sectionTitle.createRun();
            sectionRun.setBold(true);
            sectionRun.setFontSize(13);
            sectionRun.setText("Informations détaillées");
            sectionTitle.setSpacingAfter(200);

            XWPFTable fieldTable = doc.createTable(fieldCount, 2);
            int rowIdx = 0;
            for (Map.Entry<String, String> e : values.entrySet()) {
                if (isSystemField(e.getKey())) continue;
                setCell(fieldTable.getRow(rowIdx).getCell(0), e.getKey(), true, 10);
                setCell(fieldTable.getRow(rowIdx).getCell(1), e.getValue(), false, 10);
                rowIdx++;
            }
        }

        XWPFParagraph footer = doc.createParagraph();
        footer.setAlignment(ParagraphAlignment.CENTER);
        footer.setSpacingBefore(400);
        XWPFRun footerRun = footer.createRun();
        footerRun.setFontSize(9);
        footerRun.setColor("777777");
        footerRun.setText("Document officiel généré par le système de gestion des demandes Synelia");

        XWPFParagraph datePara = doc.createParagraph();
        datePara.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun dateRun = datePara.createRun();
        dateRun.setFontSize(9);
        dateRun.setColor("777777");
        dateRun.setItalic(true);
        SimpleDateFormat sdfFull = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        dateRun.setText("Généré le " + sdfFull.format(new Date()));

        return doc;
    }

    private boolean isSystemField(String key) {
        return key.equals("numeroReference") || key.equals("userNom") || key.equals("userPrenom")
                || key.equals("userEmail") || key.equals("typeDocumentLibelle") || key.equals("dateApprouve")
                || key.equals("dateSoumission");
    }

    private void setCell(XWPFTableCell cell, String text, boolean bold, int fontSize) {
        XWPFParagraph p = cell.getParagraphs().isEmpty() ? cell.addParagraph() : cell.getParagraphs().get(0);
        XWPFRun run = p.createRun();
        run.setBold(bold);
        run.setFontSize(fontSize);
        run.setText(text != null ? text : "");
    }
}
