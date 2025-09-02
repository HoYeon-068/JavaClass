package days08;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//어떤 정수를 입력받아서 약수를 구해서 출력하세요.
		//12의 약수 1 2 3 4 6 12

		
		//최대공약수 최대공배수
		// 1~n까지의 소수
		
//		Scanner scanner = new Scanner(System.in);
//		System.out.print("> 정수(n) 2개 입력 ? ");
//		int n = scanner.nextInt();  // 8
//		int j = scanner.nextInt();
//		
//		
//		for (int i = 2; i <= n/2; i++) {
//			
//		}
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("> 정수(n) 입력 ? ");
		int n = scanner.nextInt();  // 8
		
		for (int i = 1,count=0; i <= n ; i++) {
			for (int j = 1; j <=n; j++) {
				
				if (n%j==0) break;
				
				System.out.println(j);
				
			}
		}
		
		
//		System.out.println(1);
//		
//		for (int i = 2; i <= n/2; i++) {
//			if(n%i==0) {
//				System.out.println(i);
//			}
//		}
//		
//		System.out.println(n);
		
		//System.out.printf("%d %d",n,j);
		
		
		
	}//main

}//class
