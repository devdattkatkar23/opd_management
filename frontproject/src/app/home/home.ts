import { Component } from '@angular/core';
import { Ourservices } from '../ourservices/ourservices';
import { Feedback } from '../feedback/feedback';

@Component({
  selector: 'app-home',
  imports: [Ourservices,Feedback],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home {

}
