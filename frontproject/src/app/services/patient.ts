import { Injectable } from '@angular/core';
import { SERVER_URL } from '../config';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Patient } from '../models/patient';
@Injectable({
  providedIn: 'root',
})
export class PatientService {
  constructor(private http:HttpClient){}
         getAll():Observable<Patient[]>
         {
          return this.http.get<Patient[]>(SERVER_URL+"/patients")
         }
         insert(ps:Patient):Observable<Patient>
         {
          return this.http.post<Patient>(SERVER_URL+"/patients",ps)
         }
         search(id:any):Observable<Patient>
         {
          return this.http.get<Patient>(SERVER_URL+"/patients/"+id)
         }
         searchnm(nm:any):Observable<Patient>
         {
          return this.http.get<Patient>(SERVER_URL+"/patientsnm/"+nm)
         }
         delete(id:any):Observable<any>
         {
          return this.http.delete<any>(SERVER_URL+"/patients/"+id)
         }
         update(id:any,ps:Patient):Observable<Patient>
         {
          return this.http.put<Patient>(SERVER_URL+"/patients/"+id,ps)
         }
}
