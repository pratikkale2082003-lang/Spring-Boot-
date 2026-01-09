package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class bankaccount7 {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
	
	
	  private String  account_name;
	  
	  private long account_no;
	  private  double intial_balance;
	  public int getId() {
		  return id;
	  }
	  public void setId(int id) {
		  this.id = id;
	  }
	  public String getAccount_name() {
		  return account_name;
	  }
	  public void setAccount_name(String account_name) {
		  this.account_name = account_name;
	  }
	  public long getAccount_no() {
		  return account_no;
	  }
	  public void setAccount_no(long account_no) {
		  this.account_no = account_no;
	  }
	  public double getIntial_balance() {
		  return intial_balance;
	  }
	  public void setIntial_balance(double intial_balance) {
		  this.intial_balance = intial_balance;
	  }
	  
	  
}
