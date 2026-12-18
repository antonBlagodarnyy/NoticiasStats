import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import {  CountrieFrequency, StatsStore } from '../../Stores/stats.store';
import { toSignal } from '@angular/core/rxjs-interop';
import { ArticleCountResponse, NewspaperCountResponse } from '../../Services/stats-api';
import { PeriodFilterComponent } from '../../Components/stats/period-filter.component/period-filter.component';
import { ApexAxisChartSeries,  ApexXAxis,  ChartComponent } from "ng-apexcharts";

@Component({
  selector: 'app-statistics-page',
  imports: [MatCardModule, PeriodFilterComponent, ChartComponent],
  template: ` <div class="container-stats">
    <div class="stats-first">
    <div>
      <app-period-filter (periodChange)="statsStore.setPeriod($event)"></app-period-filter>
    </div>
    <mat-card appearance="outlined">
      <mat-card-header>
        <mat-card-title>Total de noticias</mat-card-title>
      </mat-card-header>
      <mat-card-content>
        <h3>{{ countStats()?.articleCount }}</h3>

      </mat-card-content>
    </mat-card>
    <mat-card appearance="outlined">
      <mat-card-header>
        <mat-card-title>Noticiero con mas noticias</mat-card-title>
      </mat-card-header>
      <mat-card-content>
        <p>{{ countStats()?.mostFrequentNewspaper }}</p>
      </mat-card-content>
    </mat-card>
    </div>
    <apx-chart [series]="series()" [chart]="chart" [xaxis]="xaxis()" />
    <apx-chart [series]="series2()" [chart]="chart" [xaxis]="xaxis2()" />
  </div>`,
  styleUrl: './statistics-page.scss',
})
export class StatisticsPage implements OnInit {
  protected statsStore = inject(StatsStore);
  countStats = toSignal<ArticleCountResponse | null>(this.statsStore.count);
  countriesFrequency = toSignal<CountrieFrequency[]>(this.statsStore.countriesFrequency);
  countNewspaper = toSignal<NewspaperCountResponse[]>(this.statsStore.countNewspaper);
  
  readonly chart = { type: "bar" as const};

 readonly series = computed<ApexAxisChartSeries>(() => [
  {
    name: 'Occurrences',
    data: this.countriesFrequency()?.map((c) => c.occurrences) ?? [],
  },
]);

readonly xaxis = computed<ApexXAxis>(() => ({
  categories: this.countriesFrequency()?.map((c) => c.country) ?? [],
}));

 readonly series2 = computed<ApexAxisChartSeries>(() => [
  {
    name: 'Occurrences',
    data: this.countNewspaper()?.map((c) => c.count) ?? [],
  },
]);

readonly xaxis2 = computed<ApexXAxis>(() => ({
  categories: this.countNewspaper()?.map((c) => c.newspaper) ?? [],
}));

  ngOnInit(): void {
    this.statsStore.defaultStart();
  
  }
}
