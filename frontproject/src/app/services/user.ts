import { Injectable } from '@angular/core';
import { SERVER_URL } from '../config';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../models/user';
import { UserDto } from '../models/userDto';
import { Logindto } from '../models/logindto';

@Injectable({
  providedIn: 'root',
})
export class UserService {
  constructor(private http:HttpClient){}
  getAll():Observable<User[]>
       {
        return this.http.get<User[]>(SERVER_URL+"/user")
       }
       insert(us:UserDto):Observable<User>
       {
        return this.http.post<User>(SERVER_URL+"/user",us,{withCredentials:true})
       }
       login(us:Logindto):Observable<User>
       {
        return this.http.post<User>(SERVER_URL+"/login",us)
       }
       search(id:any):Observable<User>
       {
        return this.http.get<User>(SERVER_URL+"/user/"+id)
       }
       delete(id:any):Observable<any>
       {
        return this.http.delete<any>(SERVER_URL+"/user/"+id)
       }
       update(id:any,us:User):Observable<User>
       {
        return this.http.put<User>(SERVER_URL+"/user/"+id,us)
       }
       logout():Observable<String>
       {
        return this.http.post<String>(SERVER_URL+"/logout",{})
       }
}
