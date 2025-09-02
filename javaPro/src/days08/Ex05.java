package days08;

public class Ex05 {
	
	public static void main(String[] args) {
		int term=1;
		int inc=1;
		int sum=0;
		
		while (term<=100) {
			sum+=term;//1
			System.out.printf("%d+",term);
			term+=inc++;
		}
		System.out.printf("=%d",sum);
	}
	
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//        // 1 2 4 7 11 16 22 29 +??? 100보다 같거나 크지않을때까지의 합
//		// 1 2 3 4 5 6 7
//		
//		int i=1;
//		int sum=1;
//		int result=0;
//		
//		do {
//			System.out.printf("%d+",sum);
//			result+=sum;
//			sum+=i;
//			i++;
//		} while (sum<=100);
//		
//		System.out.printf("\b=%d",result);
//		
//	}

}
