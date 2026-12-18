import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { Observable } from 'rxjs';
import { CountrieFrequency } from '../Stores/stats.store';


export interface ArticleCountResponse {
  articleCount: number;
  mostFrequentNewspaper: string;
}

export interface NewspaperCountResponse {
  newspaper: string;
  count: number;
}
@Injectable({
  providedIn: 'root',
})
export class StatsApiService {

  private http = inject(HttpClient);

  getCounts(start: string, end: string): Observable<ArticleCountResponse> {
    return this.http.get<ArticleCountResponse>(
      environment.apiUrl + '/api/articles/count',{params: { start: start, end: end }}
    );
  }

getNewspaperCount(start: string, end: string): Observable<NewspaperCountResponse[]> {
    return this.http.get<NewspaperCountResponse[]>(
      environment.apiUrl + '/api/articles/countByNewspaper',{params: { start: start, end: end }}
    );
  }

  getCountriesFrequency(start: string, end: string): Observable<CountrieFrequency[]> {
    return this.http.get<CountrieFrequency[]>(
      environment.apiUrl + '/api/articles/countries-frequency',{params: { start: start, end: end }}
    );
  }

}