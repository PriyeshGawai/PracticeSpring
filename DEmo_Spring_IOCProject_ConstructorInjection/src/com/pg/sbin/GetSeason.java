package com.pg.sbin;

import java.sql.Time;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("fs")
public class GetSeason {
	/*
	 * field injection
	 */
	@Autowired
	private LocalDateTime dateTime;
	@Autowired
	private Date time;
	 /*
	  * multiple autowired not allow for constructor injection bcs 
	  * it confuse to called.
	  */
	/*@Autowired
	public GetSeason(LocalDateTime dateTime, Date t) {
		System.out.println("FindSeason.FindSeason()");
		this.dateTime=dateTime;
		this.time=t;
		
	}
	*/
	
	/*
	 * multiple autowire allowed for setter injection
	 */
	/*
	@Autowired
	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}
	
	@Autowired
	public void setDateTime(Date dateTime) {
		this.time = dateTime;
	}
	
	*/
	//Business logic
	public String getSea(){
//		String month=String.valueOf(dateTime.getMonth());
		int m=dateTime.getMonthValue();
		System.out.println(m);
		
		System.out.println(time);
		
		if(m>=2 && m<=5)return "Summer";
		
		else if(m>=6 && m<=9)return "Monsoon";
		
		else return "Winter";
	}
}
