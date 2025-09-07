package com.example.demo.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name = "booking")
public class BookingEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long bookingId;
	
	
	private Date bookingDate;
	private Date journeyDate;
	private String boardingPoint;
	private String dropPoint;
	private Double fare;
	private Long contactNo;
	private Long customerId;
	
//	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "bookingId")
//	private VechileEntity vehicleentity;
	
//	

}
