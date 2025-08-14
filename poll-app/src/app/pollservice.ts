import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Poll } from './poll.models';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class Pollservice {
  private baseUrl ='http://localhost:1111/api/polls'
  constructor(private http: HttpClient){}

  createPoll(Poll:Poll): Observable<Poll>{
    return this.http.post<Poll>(this.baseUrl, Poll);
  }
// fetching the poll from the backend abd returns the array of type poll
// Observable means a stream of data
  getPolls():Observable<Poll[]>{
   return this.http.get<Poll[]>(`${this.baseUrl}/all`);
  }


  vote(votePayload: { pollid: number, optionIndex: number }): Observable<void> {
  return this.http.post<void>(`${this.baseUrl}/vote`, votePayload);
}


  
}
