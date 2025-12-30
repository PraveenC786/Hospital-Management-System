package com.jsp.HMS.DAO;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.jsp.HMS.DTO.Doctor;
import com.jsp.HMS.DTO.Hospital;
import com.jsp.HMS.DTO.Patient;

public class HospitalDao {

	EntityManager manager = JpaUtil.getEntityManager();
	
	// to add hospital
	public void addHospital(Hospital hospital) {
		EntityTransaction transaction = manager.getTransaction();
		transaction.begin();
		manager.persist(hospital);
		transaction.commit();
	}
	
	// to find a hospital based on hospital_id
	public Hospital getHospitalById(int id) {
		Hospital hospital = manager.find(Hospital.class, id);
		return hospital;
	}

	// to remove a hospital
	public void removeHospital(int id) {
		EntityTransaction transaction = manager.getTransaction();
		Hospital hosp = manager.find(Hospital.class, id);
		if(hosp != null) {
			transaction.begin();
			//1. handle the doctors
			// getting the doctor list from this hospital
			for(Doctor doctor : hosp.getDoctors()) {
				// get the patient list for each doctor
				for(Patient patient : doctor.getPatients()) {
					// removing doctor from each patient's
					patient.getDoctors().remove(doctor);					
				}
				
				doctor.setPatients(null);
				// remove appointments of the doctor
				doctor.setAppointments(null);
				
				// breaking doctor link with the hospital
				doctor.setHospital(null);
			}
			
			// 2.handle the patient
			// getting the patient list for this hospital
			for (Patient patient : hosp.getPatients()) {

				// get the doctor list for each patient
				for (Doctor doctor : patient.getDoctors()) {

					// removing patient from each doctor's patient list
					doctor.getPatients().remove(patient);
				}

				patient.setDoctors(null);

				// remove appointments of patient
				patient.setAppointments(null);

				// breaking patient link to hospital
				patient.setHospital(null);
			}
			
			// finally remove the hospital
			manager.remove(hosp);
			transaction.commit();
		} else {
			System.out.println("Hospital ID : " + id + " doesn't exist...");
		}
	}
	
	
	// to update the hospital name
	public void updateHospital(int id, String newHospName) {
		EntityTransaction transaction = manager.getTransaction();
		
		Hospital hosp = manager.find(Hospital.class , id);
		
		if(hosp != null) {
			hosp.setName(newHospName);
			transaction.begin();
			manager.merge(hosp);
			transaction.commit();
			System.out.println("Hospital details are udated...!!!");	
		}
		else {
			System.out.println("Hospital ID : "+id+
								"doesn't exist...!!!");
		}
	}

}


