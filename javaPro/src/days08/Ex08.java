package days08;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 27. 오후 4:12:54 
 * @subject   두 정수를 입력받아서 합을 출력하는 코딩
 * @content 
 */ 
public class Ex08 {

	public static void main(String[] args) {
		
		int a,b,result=0;
		Scanner scanner =new Scanner(System.in);
		
		System.out.print("a b 입력 ? ");
		a=scanner.nextInt();
		b=scanner.nextInt();
		
		//sum=a+b;
//		result=sum(a,b);//함수 호출 부분
		
		result=sum(a,b);
		
		System.out.printf("%d + %d = %d\n",a,b,result);
		
	}//main

	private static int sum(int a, int b) {
		// TODO Auto-generated method stub
		return a+b;
	}
	
//	//함수 선언 부분
//	public static int sum(int a,int b) {
//		
////		int result=a+b;
////		return result;
//		
//		return a+b;
//	}
	

}//class
