package com.vaccine.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vaccine{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	private int totalDoses;
	public int getTotalDoses() {
		return totalDoses;
	}
	public void setTotalDoses(int totalDoses) {
		this.totalDoses = totalDoses;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getDoseIntervalDays() {
		return doseIntervalDays;
	}
	public void setDoseIntervalDays(int doseIntervalDays) {
		this.doseIntervalDays = doseIntervalDays;
	}
	private String name;
	private int doseIntervalDays;
	public Vaccine() {}
}