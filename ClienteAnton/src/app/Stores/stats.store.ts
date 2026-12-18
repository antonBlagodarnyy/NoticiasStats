import { Injectable, OnInit } from '@angular/core';
import { BehaviorSubject, concatAll, filter, map, startWith, switchMap } from 'rxjs';
import { ArticleCountResponse, NewspaperCountResponse, StatsApiService } from '../Services/stats-api';
import { Utils } from '../utils/utils';

export type Period = '24h' | '7d' | 'month';
export interface CountrieFrequency {
  country: string,
  occurrences: number,
}

@Injectable({
  providedIn: 'root',
})
export class StatsStore {
  private count$ = new BehaviorSubject<ArticleCountResponse | null>(null);
  private period$ = new BehaviorSubject<Period>('7d');

  private countriesFrequency$ = new BehaviorSubject<CountrieFrequency[]>([]);
  private countNewspaper$ = new BehaviorSubject<NewspaperCountResponse[]>([]);

  readonly count = this.count$.asObservable();
  readonly period = this.period$.asObservable();

  readonly countriesFrequency = this.countriesFrequency$.asObservable();
  readonly countNewspaper = this.countNewspaper$.asObservable();


  constructor(private api: StatsApiService) { }

  public defaultStart(): void {
    this.period$
      .pipe(
        startWith('7d' as Period),
        switchMap((period) => {
          const { start, end } = Utils.getDateRange(period);

          return this.api.getCounts(
            start.toLocaleDateString('sv-SE'),
            end.toLocaleDateString('sv-SE'),
          );
        }),
      )
      .subscribe((res: ArticleCountResponse) => {
        this.count$.next(res);
      });


    const endDate = new Date();
    const startDate = new Date();
    startDate.setDate(startDate.getDate() - 31);

    this.api.getCountriesFrequency(startDate.toLocaleDateString('sv-SE'),
      endDate.toLocaleDateString('sv-SE')).subscribe((res: CountrieFrequency[]) => {
        this.countriesFrequency$.next(res);
      });

    this.api.getNewspaperCount(startDate.toLocaleDateString('sv-SE'),
      endDate.toLocaleDateString('sv-SE')).subscribe((res: NewspaperCountResponse[]) => {
        this.countNewspaper$.next(res);
      });
  }

  private loadCounts(range: Period = '7d') {
    let start = new Date();
    let end = new Date();

    switch (range) {
      case '24h':
        start.setDate(start.getDate() - 1);
        break;
      case '7d':
        start.setDate(start.getDate() - 7);
        break;
      case 'month':
        start.setMonth(start.getMonth() - 1);
        break;
    }
  }

  refresh() {
    this.loadCounts();
  }

  setPeriod(period: Period) {
    this.period$.next(period);
  }
}
