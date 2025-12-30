package com.jsp.HMS.Controller;

import java.util.Scanner;

import com.jsp.HMS.DAO.AppointmentDAO;
import com.jsp.HMS.DAO.DoctorDAO;
import com.jsp.HMS.DAO.HospitalDao;
import com.jsp.HMS.DAO.PatientDAO;
import com.jsp.HMS.DTO.Appointment;
import com.jsp.HMS.DTO.Doctor;
import com.jsp.HMS.DTO.Hospital;
import com.jsp.HMS.DTO.Patient;

public class HospitalMain {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	HospitalDao hospitalDao = new HospitalDao();
	DoctorDAO doctorDAO = new DoctorDAO();
	PatientDAO patientDAO = new PatientDAO();
	AppointmentDAO appointmentDAO = new AppointmentDAO();
	
	while(true) {
		System.out.println("----------------WELCOME TO HOSPITAL MANAGEMENT----------------");
		System.out.println("1.ADD HOSPITAL \n"
							+ "2. ADD DOCTOR \n "
							+ "3.ADD PATIENT \n"
							+ "4. BOOK APPOINTMENT \n"
							+ "5.CANCEL APPOINTMENT \n"
							+ "6.DISCHARGE PATIENT \n"
							+ "7.VIEW HOSPITAL DETAILS \n"
							+ "8.GET APPOINTMENT DETAILS \n"
							+ "9.EXIT");
		System.out.println("----------------------------------------------------------------");
		
		
		System.out.println("\n ENTER CHOICE : ");
		
		int choice = sc.nextInt();

		switch(choice) {
		
		case 1:{ // 1.ADD HOSPITAL
			Hospital hospital = new Hospital();
			
			System.out.println("Enter Hospital Name : ");
			hospital.setAddress(sc.next());
			
			System.out.println("Enter hospital address");
			hospital.setAddress(sc.next());
			
			hospitalDao.addHospital(hospital);
			System.out.println("---------------- HOSPITAL ADDED ----------------");
		} break;

		case 2:{ // 2. ADD DOCTOR
			System.out.println("Enter the hospital ID to assign the doctor : ");
			int hospid = sc.nextInt();
			Hospital hospital = hospitalDao.getHospitalById(hospid);
			
			if(hospital == null) {
				System.out.println("---------------- HOSPITAL NOT FOUND ----------------");
			} else {
				Doctor doctor = new Doctor();
				System.out.println("Enter doctor name : ");
				doctor.setName(sc.next());
				System.out.println("Enter specialization : ");
				doctor.setSpecialization(sc.next());
				
				doctorDAO.addDoctorToHospital(hospital, doctor);
				System.out.println("Dr. "+doctor.getName()+" is addded to "+hospital.getName()+ " hospital");
			}
		} break;
		
		case 3:{ // 3.ADD PATIENT 
				
			System.out.println("Enter the hospital ID o assign a patient : ");
			int hospitalid = sc.nextInt();
			Hospital hospital = hospitalDao.getHospitalById(hospitalid);
			
			if(hospital == null) {
				System.out.println("---------------- HOSPITAL NOT FOUND ----------------");
			} else {
				Patient patient = new Patient();
				System.out.println("Enter patient name : ");
				patient.setName(sc.next());
				System.out.println(sc.nextInt());
				
				patientDAO.addPatientToHospital(patient, hospital);
				System.out.println(patient.getName() +" is admitted to "+hospital.getName()+" hospital. ");
			}
		} break;
		
		// 4. BOOK APPOINTMENT
		case 4: { 
			System.out.println("Enter doctor ID : ");
			Doctor doctor =doctorDAO.getDoctorById(sc.nextInt());
			System.out.println("Enter patient ID : ");
			Patient patient = patientDAO.getPatientById(sc.nextInt());
			
			if(doctor != null) {
				if(patient != null) {
				appointmentDAO.bookAppointment(patient, doctor); 
					System.out.println("Appointment booked for the patient : " + patient.getName()
										+"to consult Dr. "+ doctor.getName());
										
					} else { System.out.println("Patient doesnt exist...");}
			
			} else {
				System.out.println("Doctor doesnt exist...");
			}
		} break;
		
		// 5.CANCEL APPOINTMENT
		case 5:{ 
			System.out.println("Enter appointment ID to cancel : ");
			appointmentDAO.cancelAppointment(sc.nextInt());
		} break;
		
		case 6:{ // 6.DISCHARGE PATIENT
			System.out.println("Enter the patient ID for discharge : ");
			patientDAO.dischargePatient(sc.nextInt());
		} break;
		
		// 7.VIEW HOSPITAL DETAILS 
		case 7 : { 
		
			System.out.println("Enter hospital ID to view details : ");
			Hospital hospital = hospitalDao.getHospitalById(sc.nextInt());
			
			if(hospital != null) {
				System.out.println("---------------- HOSPITAL DETAILS ----------------");
				
				System.out.println("HOSPITAL NAME : " + hospital.getName());
				System.out.println("HOSPITAL ADDRESS : " + hospital.getAddress());
			} else {
				System.out.println("---------------- HOSPITAL ID DOESN'T EXIST. ----------------");
			}
			
		} break;
		
		// 8.GET APPOINTMENT DETAILS
		case 8 :{
			System.out.println("Enter the appointment ID to view details : ");
			Appointment appointment = appointmentDAO.getAppointmentById(sc.nextInt());
			
			if(appointment != null) {
				System.out.println("APPOINTMENT DATE : " + appointment.getAppointmentDate());
				System.out.println("CONSULTATION DOCTOR :" + appointment.getDoctor().getName());
				System.out.println("PATIENT DETAILS : ");
				System.out.println("NAME : "+ appointment.getPatient().getName());
			} else {
				System.err.println("---------------- APPOINTMENT DOESN'T EXIST. ---------------- ");
			}
		} break;
		
		// 9.EXIT
		case 9 :{
			System.out.println("---------------- THANK YOU ---------------- ");
			System.out.println("------------------------------------------- ");
			System.out.println("APPLICATION CLOSED.");
			System.exit(0);
		} break;
		
		} // switch block end
		
		sc.close();
	}
}
}


/* the Controller work is 
 * accept the request
 * send to DAO and get the response display to UI ( USER ) . 
 */





