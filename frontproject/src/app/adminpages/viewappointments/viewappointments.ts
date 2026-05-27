import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Appointment } from '../../models/appointment';
import { AppointmentService } from '../../services/appointment';
import { App } from '../../app';

@Component({
  selector: 'app-viewappointments',
  imports: [CommonModule],
  templateUrl: './viewappointments.html',
  styleUrl: './viewappointments.css',
})
export class ViewappointmentsComponent implements OnInit {
apparr:Appointment[]=[]
constructor(private as:AppointmentService){}
ngOnInit(): void {
 this.getAllapps()   
}
getAllapps(){
  this.as.getAll().subscribe(data=>{
    this.apparr=data.filter(a=>a.status!='cancle')
    console.log(this.apparr)
  })
}
changeStatus(a:Appointment,status:any){
  a.status=status
 this.as.update(a.appointmentid,a).subscribe(data=>{
   alert("Appointment "+status)
   this.getAllapps()
 }
)}
}