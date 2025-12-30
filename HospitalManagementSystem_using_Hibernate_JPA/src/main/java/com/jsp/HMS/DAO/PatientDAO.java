package com.jsp.HMS.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.jsp.HMS.DTO.Doctor;
import com.jsp.HMS.DTO.Hospital;
import com.jsp.HMS.DTO.Patient;

public class PatientDAO {

	EntityManager manager = JpaUtil.getEntityManager();

	public void addPatientToHospital(Patient patient , Hospital hospital) {

		// setting hospital to patient
		patient.setHospital(hospital);
		// means assume, you go to patient and tell hey patient must go this hospital(CMC)

		// setting patient to hospital's patient list
		hospital.getPatients().add(patient);
		// means assume you go to hospital before patient come there , register for that patient (i.e. like get the Appointment for patient)


		EntityTransaction transaction = manager.getTransaction();

		transaction.begin();
		manager.persist(patient);
		transaction.commit();
	} 

	// to get patient by patient id
	public Patient  getPatientById(int id) {
		Patient patient = manager.find(Patient.class, id);
		return patient;
	}

	// to remove patient from hospital
	public void dischargePatient(int patient_id) {

		Patient patient = manager.find(Patient.class, patient_id);

		if(patient != null) {
			EntityTransaction transaction = manager.getTransaction();
			transaction.begin();

			// 1. remove this patient from every doctor's patient list

			// getting list of doctors associated with this patient
			List<Doctor> doctorlist = patient.getDoctors();

			// each doctor has a patient list
			for(Doctor doctor : doctorlist ) {

				// so for each doctor , we are getting the patient list
				// And from each list , we are removing this patient
				doctor.getPatients().remove(patient);
			}
			// clear the patient's doctor list
			patient.setDoctors(null);	


			// 2. remove this patient from hospital's patient list
			Hospital hospital = patient.getHospital();

			if(hospital !=null) {

				// getting the hospital's patient list , and from the list,
				// removing this patient
				hospital.getPatients().remove(patient);
				patient.setHospital(null);
			}
			// clear all associations just to avoid problems.
			patient.setDoctors(null);
			// clear the patient's appointment
			patient.setAppointments(null);

			// finally remove patient 
			manager.remove(patient);
			transaction.commit();
			System.err.println("Patient is discharged ...!!!");
		} else {
			System.err.println("Patient with ID : "+patient_id+" doesn't exist...!!!");	
		}
	}
} // class block end



/*
 * Story :
 *  Assume you are the Helper 
 *   -- who help patient to go to hospital 
 *   -- and hospital get the clients
 *   
 *   
 *   every patient's have one doctors list
 *   every doctor's have one patient list
 */