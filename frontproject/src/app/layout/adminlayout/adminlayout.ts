import { Component } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { UserService } from '../../services/user';

@Component({
  selector: 'app-adminlayout',
  imports: [RouterLink,RouterOutlet],
  templateUrl: './adminlayout.html',
  styleUrl: './adminlayout.css',
})
export class AdminlayoutComponent {
constructor(private us:UserService,private router:Router){}
logout(){
   this.us.logout().subscribe(data=>{
    localStorage.removeItem("user")
    alert("Logged Successfully")
    this.router.navigate(["/"])
   })
}
}
