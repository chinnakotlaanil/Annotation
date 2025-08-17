package com.annotations.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name="vehicle")
public class Bike {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="bike_number")
	private int bid;
	@Column(name="company")
	private String brand;
	@Column(nullable = false)
	private String color;
	@Column(name="price",nullable = false)
	private int  cost;
	@Column(unique = true,nullable =false )
//	@NotNull
	private String email;
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	

}
