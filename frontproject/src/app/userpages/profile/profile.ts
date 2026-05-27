import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Patient } from '../../models/patient';
import { CommonModule } from '@angular/common';
import { PatientService } from '../../services/patient';
import { User } from '../../models/user';

@Component({
  selector: 'app-profile',
  imports: [FormsModule,CommonModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css',
})
export class ProfileComponent {
p:Patient=new Patient()
user:User=new User()
constructor(private ps:PatientService){
  this.user=JSON.parse(localStorage.getItem("user") || "")
this.p.name=this.user.username
  ps.searchnm(this.p.name).subscribe(data=>{
    if(data!=null){
  this.p=data
 localStorage.setItem("patient",JSON.stringify(this.p))
    }

})
}
submitdata(){
this.ps.insert(this.p).subscribe(data=>{
  if(data!=null)
  {
    alert("Profile added sucessfully")
    this.p=data
    localStorage.setItem("patient",JSON.stringify(this.p))

  }
})
}
}
