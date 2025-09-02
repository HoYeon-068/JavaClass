package days09;

import com.util.MyCalendar;

public class Ex02_02 {

	public static void main(String[] args) {
		//1900~1950 윤년 체크
		for (int i = 1900; i <= 1950; i++) {
			System.out.printf("%d-%s\n",i,MyCalendar.isLeapYear(i)?"🤩":" ");
		}
	}

}
