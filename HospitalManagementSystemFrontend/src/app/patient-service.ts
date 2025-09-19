import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Patient } from './patient';

@Injectable({
  providedIn: 'root'
})
export class PatientService {
  constructor(private httpclient:HttpClient) { }

  private baseUrl="http://localhost:7717/api/patient/getAll";
  private registerUrl="http://localhost:7717/api/patient/register";

  getPatients():Observable<Patient[]>{
    return this.httpclient.get<Patient[]>(this.baseUrl);
  }

  registerPatient(patient:Patient):Observable<Patient>{
       return this.httpclient.post<Patient>(this.registerUrl,patient);
  }
}
