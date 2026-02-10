package com.vaccine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaccine.entity.Vaccine;

public interface VaccineRepository extends JpaRepository<Vaccine,Long> {

}
