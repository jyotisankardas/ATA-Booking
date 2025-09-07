package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Bookingdto;
import com.example.demo.service.BookingService;

@RestController
@RequestMapping("/booking")
public class Bookingcontroller {
	
	@Autowired
	private BookingService  bookingservice;
	
	@PostMapping("/create")
	public ResponseEntity<Bookingdto> createabooking(@RequestBody Bookingdto bookingdto){
		Bookingdto createabooking = bookingservice.createabooking(bookingdto);
		return  new ResponseEntity<Bookingdto>(createabooking,HttpStatus.CREATED);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Bookingdto> getbookingdetails(@PathVariable("id") Long id){
		Bookingdto getbookingdetails = bookingservice.getbookingdetails(id);
		return  new ResponseEntity<Bookingdto>(getbookingdetails,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{bookingid}") //here bookingid is userId
	public ResponseEntity<String> deletbookingdetails(@PathVariable("bookingid") Long bookingid){
		String deletbookingdetails = bookingservice.deletbookingdetails(bookingid);
		return  new ResponseEntity<String>(deletbookingdetails,HttpStatus.OK);
	}
	

}
