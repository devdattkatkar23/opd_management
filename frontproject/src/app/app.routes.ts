import { Routes } from '@angular/router';
import { Home } from './home/home';
import { Register } from './register/register';
import { Login } from './login/login';
import { Doctorlogin } from './doctorlogin/doctorlogin';
import { Ourservices } from './ourservices/ourservices';
import { Feedback } from './feedback/feedback';
import {ManagemedicineComponent } from './adminpages/managemedicine/managemedicine';
import { PrescribeComponent } from './adminpages/prescribe/prescribe';
import { Managefeedback } from './adminpages/managefeedback/managefeedback';
import { Component } from '@angular/core';
import { GuestlayoutComponent } from './layout/guestlayout/guestlayout';
import { userguardGuard } from './guards/userguard-guard';
import { AdminlayoutComponent } from './layout/adminlayout/adminlayout';
import { UserlayoutComponent } from './layout/userlayout/userlayout';
import { PresciptionComponent } from './userpages/presciption/presciption';
import { ProfileComponent } from './userpages/profile/profile';
import { FeedbackformComponent } from './userpages/feedbackform/feedbackform';
import { BookappointmentComponent } from './userpages/bookappointment/bookappointment';
import { AppointmentstatusComponent } from './userpages/appointmentstatus/appointmentstatus';
import { ViewappointmentsComponent } from './adminpages/viewappointments/viewappointments';
import { WriteprescriptionComponent } from './adminpages/writeprescription/writeprescription';
import { AdmindashboardComponent } from './adminpages/admindashboard/admindashboard';



export const routes: Routes = [
    {
        path:'',
        component:GuestlayoutComponent,
        children:[
            {path:'',component:Home},
            {path:'register',component:Register},
    {path:'login',component:Login},
    {path:'dlogin',component:Doctorlogin},
    {path:'services',component:Ourservices},
    {path:'feedback',component:Feedback},

        ]
    },
    {
        path:'user',
        component:UserlayoutComponent,
        canActivate:[userguardGuard],
        data:{role:'USER'},
        children:[
            {path:'profile',component:ProfileComponent},
    {path:'bappointment',component:BookappointmentComponent},
    {path:'astatus',component:AppointmentstatusComponent},
    {path:'presciption',component:PresciptionComponent},
    {path:'feedbackform',component:FeedbackformComponent},
        ]
    },
    {
        path:'admin',
        component:AdminlayoutComponent,
        canActivate:[userguardGuard],
        data:{role:'ADMIN'},
        children:[
            {path:'adashboard',component:AdmindashboardComponent},
    {path:'vappointment',component:ViewappointmentsComponent},
    {path:'mmedicine',component:ManagemedicineComponent},
    {path:'prescribe',component:PrescribeComponent},
    {path:'mfeedback',component:Managefeedback},
    { path: 'writepre/:aid/:name/:gender/:age', component: WriteprescriptionComponent }
        ]
    },
    {path:'**',component:GuestlayoutComponent}
];
