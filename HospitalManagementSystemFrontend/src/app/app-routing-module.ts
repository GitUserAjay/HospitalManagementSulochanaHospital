import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AppointmentComponent } from './appointment-component/appointment-component';
import { AdminDashBoard } from './admin-dash-board/admin-dash-board';
import { Home } from './home/home';
import { UpdateAppointmentComponent } from './update-appointment-component/update-appointment-component';

const routes: Routes = [
{path:'appointments',component:AppointmentComponent},
{path:'admin',component:AdminDashBoard},
{path:'home',component:Home},
{path:'',redirectTo:'home',pathMatch:'full'},
{path:'update', component:UpdateAppointmentComponent}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
