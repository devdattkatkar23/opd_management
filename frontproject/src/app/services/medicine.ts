import { Injectable } from '@angular/core';
import { SERVER_URL } from '../config';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Medicine } from '../models/medicine';
@Injectable({
  providedIn: 'root',
})
export class MedicineService {
  constructor(private http:HttpClient){}
   getAll():Observable<Medicine[]>
       {
        return this.http.get<Medicine[]>(SERVER_URL+"/medicine")
       }
       insert(ms:Medicine):Observable<Medicine>
       {
        return this.http.post<Medicine>(SERVER_URL+"/medicine",ms)
       }
       search(id:any):Observable<Medicine>
       {
        return this.http.get<Medicine>(SERVER_URL+"/medicine/"+id)
       }
       delete(id:any):Observable<any>
       {
        return this.http.delete<any>(SERVER_URL+"/medicine/"+id)
       }
       update(id:any,ms:Medicine):Observable<Medicine>
       {
        return this.http.put<Medicine>(SERVER_URL+"/medicine/"+id,ms)
       }
}
