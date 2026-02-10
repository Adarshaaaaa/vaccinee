package com.vaccine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaccine.entity.VaccinationRecord;

public interface RecordRepository extends JpaRepository<VaccinationRecord,Long>{
	
}
