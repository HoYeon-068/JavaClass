package days09;

import java.util.Date;

public class Ex03_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Java 날짜/시간 정보를 가지고 있는 클래스
//		Date today=new Date();
//		//년도
//		int todayYear=today.getYear()+1900;
//		int todayMonth=today.getMonth()+1;
//		int todayDay=today.getDate();
//		System.out.println(todayYear);
//		System.out.println(todayMonth);
//		System.out.println(todayDay);
		//월
		//일
	}
	
	public static boolean isToday(int year,int month,int day) {
		Date today=new Date();
		//년도
		int todayYear=today.getYear()+1900;
		int todayMonth=today.getMonth()+1;
		int todayDay=today.getDate();
		
		return (todayYear==year&&todayMonth==month
				&&todayDay==day); 
	}

}
