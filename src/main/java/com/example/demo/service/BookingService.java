package com.example.demo.service;

import com.example.demo.dto.Bookingdto;

public interface BookingService {
	
	
	public Bookingdto createabooking( Bookingdto bookingdto);
	
	public Bookingdto getbookingdetails(Long id);
	
	public String deletbookingdetails(Long bookingid);
	
	public Bookingdto updatebooking(Long Id , Bookingdto bookingdto);
		

}
