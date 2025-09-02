package days04;

import java.util.Scanner;

public class Ex09_02 {

	public static void main(String[] args) {
		
		//암기 또는 기억
		// TODO Auto-generated method stub

		  String a = "kenic";
		  String b;
	      // 키보드로 부터 정수를 입력      
	      // a,b 정수값이 같은지 여부를 체크 
	      
	      Scanner scanner = new Scanner(System.in);
	      System.out.print("> b 입력 ? ");
	      b = scanner.next();
	      
	    //두 문자열 비교할 때는 문자열.equals를 사용 꼭 암기
	      System.out.println( a.equals(b)? "같다" : "다르다" );
	      System.out.println( a.equalsIgnoreCase(b)? "같다" : "다르다" );
	    //equalsIgnoreCase 대 소문자 구문 안하고 그냥 같기만 하면 트루 
	      // 꼭 암기
	      
	}

}
