import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-validation',
  standalone: true,
  imports: [
    CommonModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule
  ],
  template: `
    <div class="container">
      <div class="header">
        <h1>Validation des demandes</h1>
        <p>Gérez les demandes en attente de validation</p>
      </div>

      <div class="empty-state">
        <mat-icon class="empty-icon">check_circle</mat-icon>
        <div class="empty-title">Module de validation</div>
        <div class="empty-description">
          Cette section sera développée pour permettre aux validateurs de traiter les demandes.
        </div>
      </div>
    </div>
  `,
  styles: [`
    .container {
      max-width: 1200px;
      margin: 0 auto;
      padding: 20px;
    }

    .header {
      margin-bottom: 30px;
    }

    .header h1 {
      margin: 0 0 8px 0;
      color: #333;
    }

    .header p {
      margin: 0;
      color: #666;
    }

    .empty-state {
      text-align: center;
      padding: 60px 20px;
    }

    .empty-icon {
      font-size: 64px;
      color: #e0e0e0;
      margin-bottom: 16px;
    }

    .empty-title {
      font-size: 18px;
      font-weight: 500;
      margin-bottom: 8px;
      color: #666;
    }

    .empty-description {
      color: #999;
      margin-bottom: 24px;
    }
  `]
})
export class ValidationComponent {}