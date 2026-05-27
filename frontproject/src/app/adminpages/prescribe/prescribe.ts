import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Appointment } from '../../models/appointment';
import { AppointmentService } from '../../services/appointment';
import { Patient } from '../../models/patient';
import { PatientService } from '../../services/patient';
import { Router } from '@angular/router';

@Component({
  selector: 'app-prescribe',
  imports: [FormsModule,CommonModule],
  templateUrl: './prescribe.html',
  styleUrl: './prescribe.css',
})
export class PrescribeComponent implements OnInit {
apparr:Appointment[]=[]
parr:Patient[]=[]
constructor(private as:AppointmentService,private ps:PatientService,private router:Router){}
ngOnInit(): void {
 this.getAllapps()   
}
getAllapps(){
  this.as.getAll().subscribe(data=>{
    this.apparr=data.filter(a=>a.status=='Confirm' && a.status!="Prescibed")
    console.log(this.apparr)
    this.apparr.forEach(a=>{
      this.ps.search(a.patientid).subscribe(data=>{
        this.parr.push(data)
      })
    })
  })
}
write(aid:any,name:any,gender:any,age:any)
{
  this.router.navigate(["/admin/writepre",aid,name,gender,age])
}
}
