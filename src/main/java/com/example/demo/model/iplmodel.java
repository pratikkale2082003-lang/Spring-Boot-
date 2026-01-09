package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class iplmodel {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
		
	 private String name;
	 private  String team;
	 private  int run;
	 private  int jesno;
	 private int salary;
	 
	 public int getSalary() {
		return salary;
	}
	 public void setSalary(int salary) {
		 this.salary = salary;
	 }
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public String getTeam() {
		 return team;
	 }
	 public void setTeam(String team) {
		 this.team = team;
	 }
	 public int getRun() {
		 return run;
	 }
	 public void setRun(int run) {
		 this.run = run;
	 }
	 public int getJesno() {
		 return jesno;
	 }
	 public void setJesno(int jesno) {
		 this.jesno = jesno;
	 }
	 
	 
}
