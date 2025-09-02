package days06;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		// 두 정수 n,m입력받아서
		// 두 정수 사이의 홀수의 합을 출력
		// while문 사용
		
		int n,m,sum=0;
		@SuppressWarnings("resource")
		Scanner scanner =new Scanner(System.in);
		
		System.out.print(">n, m 입력 ?");
		n=scanner.nextInt(); // 입력 잘못=>유효성검사
		m=scanner.nextInt(); // 
		
		int min=Math.min(n,m);
		int max=Math.max(n,m);
		
		int i=min%2==0?min+1:min;
		while (i<=max) {
				System.out.printf("%d+",i);
				sum+=i;
				i+=2;
		}
		System.out.printf("\b=%d",sum);

	}

}
