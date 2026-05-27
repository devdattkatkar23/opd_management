import { Injectable } from '@angular/core';
import { SERVER_URL } from '../config';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Presciption } from '../models/presciption';
@Injectable({
  providedIn: 'root',
})
export class PresciptionServices {
  constructor(private http:HttpClient){}
  getAll():Observable<Presciption[]>
       {
        return this.http.get<Presciption[]>(SERVER_URL+"/prescription")
       }
       insert(ps:Presciption):Observable<Presciption>
       {
        return this.http.post<Presciption>(SERVER_URL+"/prescription",ps)
       }
       search(id:any):Observable<Presciption>
       {
        return this.http.get<Presciption>(SERVER_URL+"/prescription/"+id)
       }
       delete(id:any):Observable<any>
       {
        return this.http.delete<any>(SERVER_URL+"/prescription/"+id)
       }
       update(id:any,ps:Presciption):Observable<Presciption>
       {
        return this.http.put<Presciption>(SERVER_URL+"/prescription/"+id,ps)
       }
}
