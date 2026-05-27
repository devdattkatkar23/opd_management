import { Component } from '@angular/core';
import { Servicecard } from '../components/servicecard/servicecard';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-ourservices',
  imports: [Servicecard,CommonModule],
  templateUrl: './ourservices.html',
  styleUrl: './ourservices.css',
})
export class Ourservices {
services=[{image:'/assets/bpc.jpg',title:'BP Monitaring'},
      {image:'/assets/sl.jpg',title:'Saline Regulate'},
      {image:'/assets/sg.jpg',title:'Sugar Checking'},
      {image:'/assets/ct.jpg',title:'C Scan'}
]
}
