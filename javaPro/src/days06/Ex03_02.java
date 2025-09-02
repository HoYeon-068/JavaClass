package days06;

import java.util.Scanner;

public class Ex03_02 {

	public static void main(String[] args) {
		// [문제]
		// 두 정수 n, m을 입력받아서
		// 두 정수 사이의 합을 출력
		// 입력형식)
		// > n, m 입력 ? 2 5엔터
		// 출력형식)
		// > 2+3+4+5=14

		// [2]
	      /*
	      if (n > m) {
	         int temp = n;
	         n = m;
	         m = temp;
	      }
	      for (int i = n; i <= m; i++) {
	         System.out.printf("%d+", i);
	         sum += i;
	      }
	      */
	      /* [1]
	      if (n > m) {
	         for (int i = n; i >= m; i--) {
	            System.out.printf("%d+", i);
	            sum += i;
	         }
	      } else {
	         for (int i = n; i <= m; i++) {
	            System.out.printf("%d+", i);
	            sum += i;
	         }
	      }
	      */
		
		int n,m,sum=0;
		@SuppressWarnings("resource")
		Scanner scanner =new Scanner(System.in);
		
		System.out.print(">n, m 입력 ?");
		n=scanner.nextInt(); // 입력 잘못=>유효성검사
		m=scanner.nextInt(); // 
		
		int min=Math.min(n,m);
		int max=Math.max(n,m);
		for (int i = min; i <= max; i++) {
			System.out.printf("%d+",i);
			sum+=i;
		} //시험볼 때 꼭 이 방법 사용하기
		
		
//		if (n>m) {
//			int temp;
//			temp=n;
//			n=m;
//			m=temp;
//		}
//		
//		for (int i = n; i <= m; i++) {
//			System.out.printf("%d+",i);
//			sum+=i;
//		}
//		
//		System.out.printf("\b=%d",sum);

	}

}
