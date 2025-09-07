package com.example.demo.repo;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.entity.BookingEntity;


public interface BookingRepo extends CrudRepository<BookingEntity, Long>{
	
	
	public BookingEntity  findByCustomerId(Long customerId);
	
	@Modifying
	@Query(value = "delete from booking b where b.customerId=:bookingid",nativeQuery = true )
	public void deleteByBookingID(Long bookingid);

}
