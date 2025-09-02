package days05;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 22. 오전 10:11:28 
 * @subject 조건문  
 * @content 분기문
 */ 
public class Ex01 {

	public static void main(String[] args) {
		//		switch (key) {//key == 주어진 변수 or 수식
		//		case value: //값 변수 사용 불가
		//			
		//			break;
		//
		//		default:
		//			break;
		//		}

		//정수 입력받아 홀수 짝수 출력
		//switch문 사용

		int n;
		final int ZERO=0;
		//@ 경고를 아니까 더 이상 알려주지마
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		System.out.print("정수 n을 입력하세요 : ");
		n=scanner.nextInt();

		String result;
		switch (n%2) {
		case ZERO: //변수는 안되지만 상수는 가능  하나만 가능
			result ="짝수(Even Number)";
			break;
			
		default:
			result ="홀수(Odd Number)";
			break;
		}
		
		System.out.printf("%d는 \"%s\"이다.",n,result);

//		//jdk 14이상이면 사용가능 스위치문
//		String result = switch (day) {
//	    case 1 -> "월요일";
//	    case 2 -> "화요일";
//	    case 3 -> "수요일";
//	    default -> "알 수 없는 요일";
//	};
//		

	}

}
