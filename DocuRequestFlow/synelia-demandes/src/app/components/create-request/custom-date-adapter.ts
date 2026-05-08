// custom-date-adapter.ts
// Cette classe est utilisée pour adapter le format des dates pour les champs de date dans le formulaire.
// Elle est utilisée pour convertir les dates en YYYY-MM-DD et vice versa.
// Elle est utilisée pour afficher les dates dans le format YYYY-MM-DD dans le formulaire.
// Elle est utilisée pour parser les dates en YYYY-MM-DD dans le formulaire.

import { Injectable } from '@angular/core';
import { NativeDateAdapter } from '@angular/material/core';

@Injectable()
export class CustomDateAdapter extends NativeDateAdapter {
    override format(date: Date, displayFormat: Object): string {
        if (displayFormat === 'input') {
            const year = date.getFullYear();
            const month = String(date.getMonth() + 1).padStart(2, '0');
            const day = String(date.getDate()).padStart(2, '0');
            const formatted = `${year}-${month}-${day}`;
            console.log(`CustomDateAdapter - format: ${formatted}`); // Log pour débogage
            return formatted;
        }
        return super.format(date, displayFormat);
    }

    override parse(value: any): Date | null {
        if (typeof value === 'string' && value.match(/^\d{4}-\d{2}-\d{2}$/)) {
            const [year, month, day] = value.split('-').map(Number);
            console.log(`CustomDateAdapter - parse: ${value} -> ${year}-${month}-${day}`); // Log pour débogage
            return new Date(year, month - 1, day);
        }
        return super.parse(value);
    }
}