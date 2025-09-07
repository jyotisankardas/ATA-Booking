package com.example.demo.convotor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Bookingdto;
import com.example.demo.entity.BookingEntity;

@Service
public class BookingMapper {
	
	private final ModelMapper modelmapper;

	BookingMapper(){
		this.modelmapper = new ModelMapper();
	}
	
	public BookingEntity converentity(Bookingdto bookingdto) {
		return modelmapper.map(bookingdto, BookingEntity.class);
	}
	
	public Bookingdto converdto(BookingEntity bookingentity) {
		return modelmapper.map(bookingentity, Bookingdto.class);
	}
	
}
