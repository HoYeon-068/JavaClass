package com.util;

import java.util.Date;
import java.util.Scanner;

public class RrnUtils {
	
	//올 true 잘 false
	public static boolean isRrnCheck(String rrn) {
		
		int tot=0;
		int [] m = { 2,3,4,5,6,7,0,8,9,2,3,4,5 };
	      for (int i = 0; i <= 12 ; i++)   
	    	  tot += (rrn.charAt(i)-'0') * m[i]; 
	      int ㅍ = Integer.parseInt( rrn.substring(13, 14) ) ;
	      int checkSum = (11-((tot) % 11))%10;//이게..
	      return  ( checkSum == ㅍ)? true : false; 
		
	}
	
	public static boolean isBeforeBirthday(String rrn) {
		// 생일의 월/일
		int birthMonth = Integer.parseInt( rrn.substring(2, 4) );// 04
		int birthDay = Integer.parseInt( rrn.substring(4, 6) );  // 12

		// 오늘날짜의 월/일
		Date today = new Date(); 
		int todayMonth = today.getMonth() + 1; 
		int todayDay = today.getDate();

		if(  birthMonth < todayMonth || 
				( birthMonth == todayMonth  && birthDay < todayDay ) )
			return true;
		else
			return false;
	}


	public static int getAmericanAge(String rrn) {
		Date today=new Date();

		int curMonth=today.getMonth()+1;
		int curDay=today.getDate();

		int month=Integer.parseInt(rrn.substring(2,4));//04
		int day=Integer.parseInt(rrn.substring(4,6));//12




		int age=getCountingAge(rrn) + (isBeforeBirthday(rrn)?-1:0);

		return age;
	}

	public static int getCountingAge(String rrn) {

		Date today=new Date();

		int 생일년도=getCentury(rrn)+Integer.parseInt(rrn.substring(0,2));
		int 올해년도=today.getYear()+1900;//2025;


		return 올해년도-생일년도+1;
	}

	public static String getBirthday(String rrn) {

		int year=getCentury(rrn)+Integer.parseInt(rrn.substring(0,2)); //10
		int month=Integer.parseInt(rrn.substring(2,4));//04
		int day=Integer.parseInt(rrn.substring(4,6));//12



		return String.format("%d년 %d월 %d일",year,month,day);
	}

	public static boolean getNationality(String rrn) {
		// TODO Auto-generated method stub
		char gender=rrn.charAt(7);

		switch (gender) {
		case '5':case '6':case '7':case '8':
			return false;

		default:
			return true;
		}
	}

	public static int getCentury(String rrn) {

		char gender=rrn.charAt(7);

		switch (gender) {
		case '9':case '0':
			return 1800;
		case '1':case '2':case '5':case '6':
			return 1900;

		default:
			return 2000;
		}
	}


	public static boolean getGender(String rrn) {

		char gender=rrn.charAt(7);//문자


		return (gender-'0')%2==1?true:false;

	}

	public static String getRrn(Scanner scanner) {

		String regex = "^(\\d{6}-[0-9]{7})$";

		String rrn;

		do {
			System.out.print("> 주민등록번호 14자리 입력 : ");
			rrn=scanner.next();
		} while (!rrn.matches(regex));

		return rrn;
	}
}
