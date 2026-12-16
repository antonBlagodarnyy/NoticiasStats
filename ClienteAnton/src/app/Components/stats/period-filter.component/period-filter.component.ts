import { Component, EventEmitter, Output } from '@angular/core';
import { MatButtonToggleModule } from '@angular/material/button-toggle';

export type Period = '24h' | '7d' | 'month';

@Component({
  selector: 'app-period-filter',
  imports: [MatButtonToggleModule],
  template: `
    <div class="period-filter">
     <mat-button-toggle-group 
     name="period"
     [(value)]="selectedPeriod"
      (change)="selectPeriod($event.value)">
          @for (period of periods; track period.value) {
            <mat-button-toggle [value]="period.value"> 
              {{ period.label }}
            </mat-button-toggle>
          }
        </mat-button-toggle-group>
    </div>
  `,
  styleUrl: './period-filter.component.scss',
})
export class PeriodFilterComponent {
  @Output() periodChange = new EventEmitter<Period>();

  selectedPeriod: Period = '7d';

  periods: { label: string; value: Period }[] = [
    { label: 'Últimas 24 horas', value: '24h' },
    { label: 'Últimos 7 días', value: '7d' },
    { label: 'Este mes', value: 'month' },
  ];

  selectPeriod(period: Period): void {
    this.selectedPeriod = period;
    this.periodChange.emit(period);
  }
}
