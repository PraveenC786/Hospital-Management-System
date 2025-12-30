package com.jsp.HMS.DAO;

import java.time.LocalDate;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.jsp.HMS.DTO.Appointment;
import com.jsp.HMS.DTO.Doctor;
import com.jsp.HMS.DTO.Patient;

public class AppointmentDAO {

	EntityManager manager = JpaUtil.getEntityManager();
	EntityTransaction transaction = manager.getTransaction();
	
	public void bookAppointment(Patient patient , Doctor doctor) {
		
		Appointment appointment  = new Appointment();
		
		appointment.setAppointmentDate(LocalDate.now());
		appointment.setDoctor(doctor);
		appointment.setPatient(patient);
		
		// get the doctor's appointment list and add the appointment to it
		doctor.getAppointments().add(appointment);
		// get the patient's appointment list and add the appointment to it
		patient.getAppointments().add(appointment);
		
		// get the doctor's patient list and add the patient to it.
		doctor.getPatients().add( patient);
		// get the patient's doctor list and add the doctor to it.
		patient.getDoctors().add(doctor);
		
		transaction.begin();
		manager.persist(appointment);
		transaction.commit();
		
	}
	
	// to get appointment details
	public Appointment getAppointmentById(int id) {
		Appointment app = manager.find( Appointment.class, id);
		return app;
	}
	
	// to cancel the appointment
	public void cancelAppointment(int id) {
		
		Appointment appointment = manager.find(Appointment.class, id);
		if(appointment != null) {
			transaction.begin();
			// remove appointment from Doctor's appointment list
			Doctor doctor = appointment.getDoctor();
			if(doctor != null) {
			doctor.getAppointments().remove(appointment);
			appointment.setDoctor(null);
			}
			// remove appointment from Patient's appointment list
			Patient patient = appointment.getPatient();
			if(patient != null) {
				patient.getAppointments().remove(appointment);
				appointment.setPatient(null);
			}
			// now remove appointment
			manager.remove(appointment);
			transaction.commit();
			System.out.println("Appointment is cancelled...!!!");
		} else {
			System.out.println("Appointment with ID : "+id+" doesn't exist...!!!");
		}
	}
}
