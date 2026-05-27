import { Component, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AppointmentService } from '../../services/appointment';
import { Appointment } from '../../models/appointment';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Presciption } from '../../models/presciption';
import { Dose } from '../../models/dose';
import { MedicineService } from '../../services/medicine';
import { Medicine } from '../../models/medicine';
import { PresciptionServices } from '../../services/presciption';

@Component({
  selector: 'app-writeprescription',
  imports: [CommonModule,FormsModule],
  templateUrl: './writeprescription.html',
  styleUrl: './writeprescription.css',
})
export class WriteprescriptionComponent {
  aid=0
  name=""
  gender=""
  age=""
app:Appointment=new Appointment()
pre:Presciption=new Presciption()
marr:Medicine[]=[]
as:AppointmentService=inject(AppointmentService)
ms:MedicineService=inject(MedicineService)
ps:PresciptionServices=inject(PresciptionServices)
router:Router=inject(Router)
constructor(private route:ActivatedRoute){
this.aid=route.snapshot.params["aid"]
this.name=route.snapshot.params["name"]
this.gender=route.snapshot.params["gender"]
this.age=route.snapshot.params["age"]
this.as.search(this.aid).subscribe(data=>{
  if(data!=null)
    this.app=data
})
this.ms.getAll().subscribe(data=>{
  if(data!=null)
    this.marr=data
})
this.pre.appointmentid=this.aid
this.pre.instructions=""
this.pre.presciptiondate=new Date()
this.pre.doses=[]
this.add_dose()
}
add_dose()
{
  var ds:Dose=new Dose()
  ds.medicinename=""
  ds.morningdose=""
  ds.afternoondose=""
  ds.eveningdose=""
  ds.quantity=""
  ds.type=""
  
  if(this.pre.doses)
  this.pre.doses.push(ds)

}
submitdata()
{
   this.ps.insert(this.pre).subscribe(data=>{
    if(data!=null)
    {
      alert("Presciption Added Sucessfully")
      this.app.status="Prescibed"
      this.as.update(this.aid,this.app).subscribe(data=>{
        alert("Presciption Added Sucessfully")
      })
      this.router.navigate(["/admin/prescribe"])
    }
   })
}
}
