package days06;

import java.util.stream.IntStream;

public class Ex03 {

	public static void main(String[] args) {

		//람다와 스트림
		//		int sum=IntStream.rangeClosed(1, 10).sum();

		//		int sum=IntStream
		//				.rangeClosed(1, 10)
		//				.filter(n->n%2!=0)//-> 람다 연산자 람다식
		//				.sum();
		//		int sum=0;
		//		for (int i = 1; i <= 10; i++) {
		//			System.out.printf("%d+",i);
		//			sum+=i;
		//		}
		//		System.out.printf("\b=%d",sum);
		
		
		int n=5;
		int sum=0;
		for (int i = 1; i <= 5; i++) {
			System.out.printf("%d+",i);
			sum+=i;
		}
		System.out.printf("\b=%d",sum);

	}

}
