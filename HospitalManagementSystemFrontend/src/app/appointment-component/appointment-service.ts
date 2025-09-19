import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Appointment } from './appointment';

@Injectable({
  providedIn: 'root'
})
export class AppointmentService {
  constructor(private httpclient:HttpClient){ }
  private baseurl="http://localhost:7717/api/doctor/getAll";
  private posturl= "http://localhost:7717/api/doctor/registerAppointment";
  private deleteurl="http://localhost:7717/api/doctor/deleteAppointment"

  getAllAppointments():Observable<Appointment[]>{
    return this.httpclient.get<Appointment[]>(this.baseurl);

  }
  registerAppointment(ap:Appointment):Observable<Appointment>{
    return this.httpclient.post<Appointment>(this.posturl,ap);
  }

  deleteAppointment(id:number){
      return this.httpclient.delete<void>(`${this.deleteurl}/${id}`);
  }
}
