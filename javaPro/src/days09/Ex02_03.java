package days09;

import com.util.MyCalendar;

public class Ex02_03 {

	public static void main(String[] args) {
		//1년 ~ 2025년까지 총 몇번의 윤년이 있는지 출력
//		int count=0;
//		
//		for (int i = 1; i <= 2025; i++) {
//			if (i%4==0&&i%100!=0||i%400==0) 
//				count++;
//		}
//		System.out.println(count);//결과 491
		
//		int count=0;
//		for (int i = 1; i <= 2025; i++) {
//			if (MyCalendar.isLeapYear(i)) count++;
//		}
		
		int count=2025/4-2025/100+2025/400;
		System.out.println(count);
		
	}//main

}//class
