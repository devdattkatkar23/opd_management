import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Appointment } from '../../models/appointment';
import { Patient } from '../../models/patient';
import { AppointmentService } from '../../services/appointment';

@Component({
  selector: 'app-bookappointment',
  imports: [FormsModule],
  templateUrl: './bookappointment.html',
  styleUrl: './bookappointment.css',
})
export class BookappointmentComponent {
app:Appointment=new Appointment()
p:Patient=new Patient()
constructor(private as:AppointmentService){
  this.p=JSON.parse(localStorage.getItem("patient") || "")
}
submitdata(){
  this.app.patientid=this.p.patientid
  this.app.status="Booked"
 this.as.insert(this.app).subscribe(data=>{
  alert("Appointment Booked,we will confirm shortly")
 })
}
}
