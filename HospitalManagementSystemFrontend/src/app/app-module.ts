import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { AdminDashBoard } from './admin-dash-board/admin-dash-board';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { AppointmentComponent } from './appointment-component/appointment-component';
import { FormsModule } from '@angular/forms';
import { Home } from './home/home';
import { UpdateAppointmentComponent } from './update-appointment-component/update-appointment-component';

@NgModule({
  declarations: [
    App,
    AdminDashBoard,
    AppointmentComponent,
    Home,
    UpdateAppointmentComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners()
  ],
  bootstrap: [App]
})
export class AppModule { }
