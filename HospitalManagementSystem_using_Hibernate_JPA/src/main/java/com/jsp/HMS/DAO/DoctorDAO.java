package com.jsp.HMS.DAO;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.jsp.HMS.DTO.Doctor;
import com.jsp.HMS.DTO.Hospital;
import com.jsp.HMS.DTO.Patient;

public class DoctorDAO {

	EntityManager manager = JpaUtil.getEntityManager();
	EntityTransaction transaction = manager.getTransaction();
	
	// to add doctor to the hospital
	public void addDoctorToHospital(Hospital hospital, Doctor doctor) {
		
		//
		doctor.setHospital(hospital);
		
		hospital.getDoctors().add(doctor);
		 
		transaction.begin();
		manager.persist(doctor);
		transaction.commit();
	}
	
	// getDoctorById
	public Doctor  getDoctorById(int id) {
		Doctor doctor = manager.find(Doctor.class, id);
		return doctor;
	}
	
	
	// update Doctor
	
	public void updateDoctor(int id, String newName,String newSpecialization) {
		
		Doctor doc = manager.find(Doctor.class, id);
		
		if(doc != null) {
			
			doc.setName(newName);
			doc.setSpecialization(newSpecialization);
			
			transaction.begin();
			manager.merge(doc);
			transaction.commit();
			System.out.println("Doctor details are updated...!!!");
			
		}
		else {
			System.out.println("DOctor with ID : "+id
					+" doesn't exist...!!!");
		}
	}
	
	// to remove doctor object
	public void deleteDoctor(int doctorid) {
		EntityTransaction transaction = manager.getTransaction();
		
		Doctor doc =
		manager.find(Doctor.class , doctorid);
		
		if(doc != null) {
			transaction.begin();
			
			// get the hospital in which doctors works
			Hospital hospital = doc.getHospital();
			
			if(hospital != null) {
				// getting the doctor list for this hospital
				// And removing the doc from the hospital's doctor list
				hospital.getDoctors().remove(doc);
				
				
				// getting the patient list for this particular doctor
				for(Patient patient : doc.getPatients()) {
					
					// removing doc from all patients list
					patient.getDoctors().remove(doc);
					
				}
				// clear all associations just to avoid problems.
				doc.setHospital(null);
				doc.setAppointments(null);
				doc.setPatients(null);
				
				manager.remove(doc);
				transaction.commit();
				System.out.println("Doctor details are removed...!!!");
				
			}
			else {
				System.out.println("Doctor with ID : " + doctorid
									+"doesn't exist...!!! ");
			}
		}
	}
	
	
}
