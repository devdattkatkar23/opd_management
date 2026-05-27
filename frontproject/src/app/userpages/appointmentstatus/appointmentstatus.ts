import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Appointment } from '../../models/appointment';
import { Patient } from '../../models/patient';
import { AppointmentService } from '../../services/appointment';

@Component({
  selector: 'app-appointmentstatus',
  imports: [CommonModule],
  templateUrl: './appointmentstatus.html',
  styleUrl: './appointmentstatus.css',
})
export class AppointmentstatusComponent {
apparr:Appointment[]=[]
p:Patient=new Patient()

constructor(private as:AppointmentService){
 this.p=JSON.parse(localStorage.getItem("patient") || "")
  as.getAll().subscribe(data=>{
   this.apparr=data.filter(a=>a.patientid==this.p.patientid)
    console.log(this.apparr)
  })
}
cancleapp(a:Appointment){
  if(a.status=="Booked")
  {
  a.status="Cancle"
  this.as.update(a.appointmentid,a).subscribe(data=>{
   alert("Appointment Canclled")
  })
}
else
{
  alert("Can not cancle")
}
}
}
