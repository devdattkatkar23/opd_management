import { CanActivateFn, Router } from '@angular/router';
import { User } from '../models/user';
import { inject } from '@angular/core';

export const userguardGuard: CanActivateFn = (route, state) => {
  var user=localStorage.getItem("user") ||""
  var u:User=JSON.parse(user) as User
  var role=route.data["role"]
  if(role===u.role)
  {
    return true
  }
  var router=inject(Router)
  router.navigate(["/login"])
  return false;
};
