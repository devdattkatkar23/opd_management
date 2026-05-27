import { Component, inject, OnInit } from '@angular/core';
import { AppointmentService } from '../../services/appointment';
import { Appointment } from '../../models/appointment';
import { MedicineService } from '../../services/medicine';
import { Medicine } from '../../models/medicine';
import { UserService } from '../../services/user';
import { User } from '../../models/user';
import { PresciptionServices } from '../../services/presciption';
import { Presciption } from '../../models/presciption';

@Component({
  selector: 'app-admindashboard',
  imports: [],
  templateUrl: './admindashboard.html',
  styleUrl: './admindashboard.css',
})
export class AdmindashboardComponent implements OnInit{
 as:AppointmentService=inject(AppointmentService)
 apparr:Appointment[]=[]
 ms:MedicineService=inject(MedicineService)
 marr:Medicine[]=[]
 us:UserService=inject(UserService)
 uarr:User[]=[]
 ps:PresciptionServices=inject(PresciptionServices)
 parr:Presciption[]=[]
 ngOnInit(): void {
     this.ms.getAll().subscribe(data=>{
      this.marr=data
     })
     this.as.getAll().subscribe(data=>{
      this.apparr=data
     })
     this.ps.getAll().subscribe(data=>{
      this.parr=data
     })
     this.us.getAll().subscribe(data=>{
      this.uarr=data
     })
 }
}
