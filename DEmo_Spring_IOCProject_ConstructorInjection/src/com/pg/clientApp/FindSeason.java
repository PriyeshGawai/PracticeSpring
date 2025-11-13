package com.pg.clientApp;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.pg.sbin.GetSeason;

public class FindSeason {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileSystemXmlApplicationContext applicationContext=new FileSystemXmlApplicationContext("src/com/pg/cfgs/applicationContext.xml");
		
		 Object obj=applicationContext.getBean("fs");
		 
		 GetSeason gs=(GetSeason)obj;
		
		 String r=gs.getSea();
		System.out.println("Current Season: "+r);
		
		applicationContext.close();
	}

}
