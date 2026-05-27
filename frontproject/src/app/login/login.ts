import { Component } from '@angular/core';
import { User } from '../models/user';
import { FormsModule } from '@angular/forms';
import { Logindto } from '../models/logindto';
import { UserService } from '../services/user';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  imports: [FormsModule,CommonModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
u:Logindto= new Logindto()
constructor(private us:UserService,private router:Router){}
submitdata(){
this.us.login(this.u).subscribe((data) =>{
  if(data!=null)
    {
  localStorage.setItem("user",JSON.stringify(data))
  alert("Login Sucessfully")
  if(data.role=='USER')
    this.router.navigate(["user/profile"])
  else
    this.router.navigate(["admin/adashboard"])
  }
},(err)=>{
   alert("Invalid Username and Password")
})
}
}
