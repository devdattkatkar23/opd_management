import { Component, OnInit } from '@angular/core';
import { Medicine } from '../../models/medicine';
import { MedicineService } from '../../services/medicine';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-managemedicine',
  imports: [FormsModule,CommonModule],
  templateUrl: './managemedicine.html',
  styleUrl: './managemedicine.css',
})
export class ManagemedicineComponent implements OnInit {

  med:Medicine=new Medicine()
  marr:Medicine[]=[]    
  updateflag=false
  constructor(private ms: MedicineService){}

  ngOnInit(): void {
    this.getallmedicine();   
  }


  getallmedicine() {
    this.ms.getAll().subscribe(data => {
      this.marr = data;
      console.log(this.marr);
      console.log(data)
    });
  }

  submitdata(){
    if(this.updateflag)
    {
       this.ms.update(this.med.medicineid,this.med).subscribe(data=>{
        if(data!=null)
          alert("Medicine updated")
        this.getallmedicine()
        this.updateflag=false
       })
    }
    else
    {
  this.ms.insert(this.med).subscribe(data=>{
    if(data!=null){
      alert("Medicine Added Successfully");
      this.getallmedicine()
    }
  })
}
}
deletemed(mid:any){
  let ans=confirm("Sure to delete?")
  if(ans)
  {
   this.ms.delete(mid).subscribe(data=>{
    this.getallmedicine()
   })
  }
}
updatemed(mid:any){
  this.ms.search(mid).subscribe(data=>{
    if(data!=null)
    {
      this.med=data
      this.updateflag=true
    }
  })
}
}