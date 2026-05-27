import { Injectable } from '@angular/core';
import { SERVER_URL } from '../config';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Appointment } from '../models/appointment';
@Injectable({
  providedIn: 'root',
})
export class AppointmentService {
  constructor(private http:HttpClient){}
   getAll():Observable<Appointment[]>
   {
    return this.http.get<Appointment[]>(SERVER_URL+"/appointment")
   }
   insert(ap:Appointment):Observable<Appointment>
   {
    return this.http.post<Appointment>(SERVER_URL+"/appointment",ap)
   }
   search(id:any):Observable<Appointment>
   {
    return this.http.get<Appointment>(SERVER_URL+"/appointment/"+id)
   }
   delete(id:any):Observable<any>
   {
    return this.http.delete<any>(SERVER_URL+"/appointment/"+id)
   }
   update(id:any,ap:Appointment):Observable<Appointment>
   {
    return this.http.put<Appointment>(SERVER_URL+"/appointment/"+id,ap)
   }
  }

