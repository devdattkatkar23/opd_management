
import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-servicecard',
  imports: [],
  templateUrl: './servicecard.html',
  styleUrl: './servicecard.css',
})
export class Servicecard {
@Input() image=""
@Input() title=""
}
