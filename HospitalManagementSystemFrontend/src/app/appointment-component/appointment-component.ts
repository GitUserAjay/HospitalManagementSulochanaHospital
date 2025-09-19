import { Component } from '@angular/core';
import { Appointment } from './appointment';
import { AppointmentService } from './appointment-service';

@Component({
  selector: 'app-appointment-component',
  standalone: false,
  templateUrl: './appointment-component.html',
  styleUrl: './appointment-component.css'
})
export class AppointmentComponent {

  appointment:Appointment={  //providing a null appointment object it will be fille by from data usig ngmodel
  
    name:"",
    age:"",
    symptoms:"",
    number:""
  };

  aplist:Appointment[]=[];
  constructor(private apservice:AppointmentService){}

  ngOnInit():void{
    this.getAllAppointments();
  }
  getAllAppointments():void{
    this.apservice.getAllAppointments().subscribe(data=>{this.aplist=data;});
  }
  onSubmit():void{
      this.registerAppointment();
  }
  registerAppointment():void{
    console.log(this.appointment);
    this.apservice.registerAppointment(this.appointment).subscribe(data=>{this.aplist.push(data),console.log(data);});
  }

  deleteAppointment(id:number | undefined):void{
    if(id && confirm("are you sure to delete?")){
      this.apservice.deleteAppointment(id).subscribe(()=>{console.log("deleted succesffully");this.getAllAppointments();});
    }
 }
}