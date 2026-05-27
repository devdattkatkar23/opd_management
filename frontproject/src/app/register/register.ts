import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { UserService } from '../services/user';
import { User } from '../models/user';
import { UserDto } from '../models/userDto';
import { CommonModule } from '@angular/common';
@Component({
  selector: 'app-register',
  imports: [FormsModule,CommonModule],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {
user:UserDto=new UserDto()
constructor(private us:UserService){}

submitdata(regform:any){
  if(regform.valid)
  {
  this.user.role="USER"
  this.us.insert(this.user).subscribe(data=>{
    if(data!=null)
    {
      alert("Registration successfull")
    }
  })
}
else
{
  alert("Please valid info")
}
}

}
