package com.klef.fsad.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class payment {
	@Id
	private int pid;
	private LocalDate date;
	private String name;
	private boolean Status;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isStatus() {
		return Status;
	}
	public void setStatus(boolean status) {
		Status = status;
	}
	@Override
	public String toString() {
		return "payment [pid=" + pid + ", date=" + date + ", name=" + name + ", Status=" + Status + "]";
	}

}
