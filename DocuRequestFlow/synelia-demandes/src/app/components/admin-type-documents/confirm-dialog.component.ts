import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatDialogModule, MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

@Component({
    selector: 'app-confirm-dialog',
    standalone: true,
    imports: [CommonModule, MatDialogModule, MatButtonModule, MatIconModule],
    template: `
        <div class="confirm-dialog">
            <div class="confirm-header">
                <mat-icon color="warn">{{data.icon || 'warning'}}</mat-icon>
                <h2>{{data.title || 'Confirmation'}}</h2>
            </div>
            <mat-dialog-content>
                <p>{{data.message}}</p>
                <p *ngIf="data.subMessage" class="sub-message">{{data.subMessage}}</p>
            </mat-dialog-content>
            <mat-dialog-actions align="end">
                <button mat-button (click)="dialogRef.close(false)">Annuler</button>
                <button mat-raised-button color="warn" (click)="dialogRef.close(true)">
                    {{data.confirmText || 'Confirmer'}}
                </button>
            </mat-dialog-actions>
        </div>
    `,
    styles: [`
        .confirm-dialog {
            min-width: 350px;
        }
        .confirm-header {
            display: flex;
            align-items: center;
            gap: 12px;
            margin-bottom: 16px;
        }
        .confirm-header mat-icon {
            font-size: 32px;
            width: 32px;
            height: 32px;
        }
        .confirm-header h2 {
            margin: 0;
            color: #f44336;
        }
        mat-dialog-content p {
            font-size: 16px;
            line-height: 1.5;
        }
        .sub-message {
            color: #666;
            font-size: 14px;
            margin-top: 8px;
        }
    `]
})
export class ConfirmDialogComponent {
    constructor(
        public dialogRef: MatDialogRef<ConfirmDialogComponent>,
        @Inject(MAT_DIALOG_DATA) public data: {
            title?: string;
            message: string;
            subMessage?: string;
            confirmText?: string;
            icon?: string;
        }
    ) {}
}