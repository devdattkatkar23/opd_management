import { Component } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { UserService } from '../../services/user';

@Component({
  selector: 'app-userlayout',
  imports: [RouterLink,RouterOutlet],
  templateUrl: './userlayout.html',
  styleUrl: './userlayout.css',
})
export class UserlayoutComponent {
  constructor(private us:UserService,private router:Router){}
logout(){
   this.us.logout().subscribe(data=>{
    localStorage.removeItem("user")
    alert("Logged out Successfully")
    this.router.navigate(["/"])
   })
}
}
