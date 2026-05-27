import { Injectable } from '@angular/core';
import { SERVER_URL } from '../config';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Dose } from '../models/dose';
@Injectable({
  providedIn: 'root',
})
export class DoseService {
  constructor(private http:HttpClient){}
  getAll():Observable<Dose[]>
     {
      return this.http.get<Dose[]>(SERVER_URL+"/dose")
     }
     insert(ds:Dose):Observable<Dose>
     {
      return this.http.post<Dose>(SERVER_URL+"/dose",ds)
     }
     search(id:any):Observable<Dose>
     {
      return this.http.get<Dose>(SERVER_URL+"/dose/"+id)
     }
     delete(id:any):Observable<any>
     {
      return this.http.delete<any>(SERVER_URL+"/dose/"+id)
     }
     update(id:any,ds:Dose):Observable<Dose>
     {
      return this.http.put<Dose>(SERVER_URL+"/dose/"+id,ds)
     }
}
