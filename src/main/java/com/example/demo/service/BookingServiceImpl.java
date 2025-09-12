package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.convotor.BookingMapper;
import com.example.demo.dto.Bookingdto;
import com.example.demo.entity.BookingEntity;
import com.example.demo.repo.BookingRepo;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService {
	
	@Autowired
	private BookingRepo bookingrepo;
	
	@Autowired
	private BookingMapper bookingmapper;

	@Override
	public Bookingdto createabooking(Bookingdto bookingdto) {
		BookingEntity save = bookingrepo.save(bookingmapper.converentity(bookingdto));
		return bookingmapper.converdto(save);
	}

	@Override
	public Bookingdto getbookingdetails(Long id) {
		Optional<BookingEntity> byId = bookingrepo.findById(id);
		return bookingmapper.converdto(byId.get());
	}

	@Override
	@Transactional
	public String deletbookingdetails(Long bookingid) {
		if(bookingrepo.findByCustomerId(bookingid)!=null) {
			bookingrepo.deleteByBookingID(bookingid);
			return " Booking id "+bookingid +"has deleted ";
		}
		return " Booking id "+bookingid +"has not deleted ";
	}

	@Override
	public Bookingdto updatebooking(Long Id, Bookingdto bookingdto) {
		BookingEntity save=null;
		if(bookingrepo.findById(Id)!=null) {
			BeanUtils.copyProperties(bookingdto, BookingEntity.class);
			BookingEntity bookingentity=new BookingEntity();
			bookingentity.setBookingId(Id);
			 save = bookingrepo.save(bookingentity);
		}
		return bookingmapper.converdto(save);
	}

}
