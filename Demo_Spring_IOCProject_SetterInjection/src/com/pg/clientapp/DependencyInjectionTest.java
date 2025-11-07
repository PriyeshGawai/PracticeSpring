package com.pg.clientapp;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.pg.sbin.WishMsgGenrator;

public class DependencyInjectionTest {

	public static void main(String[] args) {
		// Create the IOC container
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/pg/cfgs/applicationContext.xml");
		
		//get target Spring bean class obj from the ioc container
		
		Object obj=ctx.getBean("wmg");
		
//		String resuslt=obj.generateWishMsg("Priyesh"); need douncasting
		
		WishMsgGenrator wish=(WishMsgGenrator)obj;
		
		//involk the b method
		String result = wish.generateWishMsg("Priyesh");
		System.out.println("Result: "+result);
		
		//close the IOC container
		
		ctx.close();
	}

}
