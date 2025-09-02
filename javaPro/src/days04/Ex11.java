package days04;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 21. 오후 3:44:20 
 * @subject   제어문
 * @content  
 */ 
public class Ex11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//입력받은 정수가 짝수면 짝수 홀수면 홀수 라는 문자열 출력
		int n;

		//@ 경고를 아니까 더 이상 알려주지마
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		System.out.print("정수 n을 입력하세요 : ");
		n=scanner.nextInt();

//		if (n%2==0) 			
//			System.out.println("짝수(Even Number)");
//		
//		
//		if (n%2==1) 		
//			System.out.println("홀수(Odd Number)");
		
		if (n%2==0) {
			System.out.println("짝수(Even Number)");
		} else {
			System.out.println("홀수(Odd Number)");
		}
		

		

	}

}
