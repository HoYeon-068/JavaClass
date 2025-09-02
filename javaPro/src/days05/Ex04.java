package days05;

public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		for (int i = 1; i <= 10; i++) {
//			if(i>5)
//				break;//완전히 종료
			if(i==6)
				continue;//아래코딩 실행하지않고 위로
			System.out.printf("%d+",i);
			sum+=i;
		}
		System.out.printf("=%d",sum);
	}

}
