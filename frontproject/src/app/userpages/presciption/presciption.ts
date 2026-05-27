import { Component } from '@angular/core';
import { Appointment } from '../../models/appointment';
import { Patient } from '../../models/patient';
import { PresciptionServices } from '../../services/presciption';
import { AppointmentService } from '../../services/appointment';
import { CommonModule } from '@angular/common';
import { Presciption } from '../../models/presciption';


@Component({
  selector: 'app-presciption',
  imports: [CommonModule],
  templateUrl: './presciption.html',
  styleUrl: './presciption.css',
})
export class PresciptionComponent {
parr:Presciption[]=[]
apparr:Appointment[]=[]
appid:any[]=[]
p:Patient=new Patient()
constructor(private ps:PresciptionServices,as:AppointmentService){
   this.p=JSON.parse(localStorage.getItem("patient") || "")
  as.getAll().subscribe(data=>{
    this.apparr=data.filter(a=>a.patientid==this.p.patientid)
    console.log(this.apparr)
    for(var i=0;i<this.apparr.length;i++)
    {
      this.appid[i]=this.apparr[i].appointmentid
    }
  })
  ps.getAll().subscribe(data=>{
   data.forEach(pr=>{
    if(this.appid.indexOf(pr.appointmentid)>-1)
      this.parr.push(pr)
   })
  })
}
print_pre(i:any){
  var data=document.body.innerHTML
  var dv=document.getElementById("card"+i)
  
 
  if(dv){
  document.body.innerHTML=dv.innerHTML
  window.print()
  }
  
  document.body.innerHTML=data
  
}
}
