package days09;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 28. 오전 9:36:34 
 * @subject   년도를 입력받아 윤년/평년 출력 코딩
 * @content 
 */ 
public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//400년 -> 97일
		//치윤법
		//1) 4의 배수 년도 -> 2/29 1주 25
		//2) 100의 배수 년도 -1 추가 -4
		//3) 400의 배수 년도는 1추가
		
		  /*      [치윤법]  && ||
	       *      ① 서력 기원 연수가 4로 나누어 떨어지는 해는 우선 윤년으로 하고,  
	       *      ② 그 중에서 100으로 나누어 떨어지는 해는 평년으로 하며, 
	       *      ③ 다만 400으로 나누어 떨어지는 해는 다시 윤년으로 정하였다 */
		
		Scanner scanner =new Scanner(System.in);
		
		int year;
		year=getYear(scanner);
//		System.out.println(year);
		
//		isLeapYear(year)
		
		if (isLeapYear(year)) {
			System.out.println("윤년");
		} else {
			System.out.println("평년");

		}
		
	}

	private static boolean isLeapYear(int year) {
		
		
		
		return year%4==0&&year%100!=0||year%400==0;
	}

	private static int getYear(Scanner scanner) {
		// TODO Auto-generated method stub
		String regex="\\d+";//? 0아니면 1  + 1자리 이상의 숫자
		String input;
		do {
			System.out.print("> 년도 입력 ? ");
			input=scanner.next();
		} while (!input.matches(regex));
		
		int year=Integer.parseInt(input);
		return year;
	}

}
