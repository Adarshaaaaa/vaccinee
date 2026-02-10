package com.vaccine.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vaccine.entity.VaccinationRecord;
import com.vaccine.entity.Vaccine;
import com.vaccine.repository.RecordRepository;
import com.vaccine.repository.VaccineRepository;


@Service
public class VaccineService {

    @Autowired 
    private RecordRepository recordRepo;
    @Autowired
    private VaccineRepository vaccineRepo;

	public void saveVaccine(Long vaccineId, LocalDate /* dateTaken */ firstDoseDate) {
    	 Vaccine vaccine = vaccineRepo.findById(vaccineId).orElseThrow();
    	 LocalDate doseDate = firstDoseDate;
    	 for (int dose = 1; dose <= vaccine.getTotalDoses(); dose++) {

             String status;
             if (doseDate.isBefore(LocalDate.now())) {
                 status = "OVERDUE";
             } else if (doseDate.equals(LocalDate.now())) {
                 status = "DUE TODAY";
             } else {
                 status = "UPCOMING";
             }
			
    	 
    	 VaccinationRecord record=new VaccinationRecord();
    	 record.setVaccine(vaccine);
    	
    	 record.setDoseNumber(dose);
         record.setDateTaken(doseDate);
         record.setNextDueDate(doseDate.plusDays(vaccine.getDoseIntervalDays()));
         record.setStatus(status);

         recordRepo.save(record);
         doseDate = doseDate.plusDays(vaccine.getDoseIntervalDays());}
    	 
     }
     public List<VaccinationRecord> getAllRecords() {
         return recordRepo.findAll();
     }
}