import { Component } from '@angular/core';
import { Patient } from '../patient';
import { PatientService } from '../patient-service';

@Component({
  selector: 'app-admin-dash-board',
  standalone: false,
  templateUrl: './admin-dash-board.html',
  styleUrl: './admin-dash-board.css'
})
export class AdminDashBoard {
  PatientList:Patient[]=[];

  p: Patient ={
    patientname: "",
    age: "",
    blood: "",
    fees: "",
    urgency: "",
    prescription: "",
    dose: ""
  }

   constructor(private ps:PatientService){}
ngOnInit():void{
this.getPatients();
}  

   getPatients():void{
    this.ps.getPatients().subscribe(data=>{this.PatientList=data;});
    } 

    registerPatient():void{
        this.ps.registerPatient(this.p).subscribe(data=>{this.PatientList.push(data);console.log(data);});
    }

    onSubmit():void{
        this.registerPatient();
    }
  }
