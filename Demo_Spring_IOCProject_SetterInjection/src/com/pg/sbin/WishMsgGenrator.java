package com.pg.sbin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component("wmg")
public class WishMsgGenrator {

	// has a relationship
	private LocalDateTime dateTime;
	
	
	public WishMsgGenrator() {
		System.out.println("WishMsgGenrator: Default constructor create");
	}

	// Setter method for setter injection
	@Autowired
	public void setDatetime(LocalDateTime datetime) {
		System.out.println("WishMsgGenrator.setDatetime()");
		this.dateTime = datetime;
	}
	
//	b.method
	public String generateWishMsg(String user) {
		System.out.println("WishMsgGenrator.generateWishMsg()");
		//Get current hours of day
		int hour=dateTime.getHour();
		
		//generate the wish msg
		
		if(hour < 12)
			return "Good Morning " +user;
		
		else if(hour < 16)
			return "Good Afternoon " +user;
		
		else if (hour < 20)
			return "Good evening "+user;
		
		else 
			return "Good night "+user;
	}

}
