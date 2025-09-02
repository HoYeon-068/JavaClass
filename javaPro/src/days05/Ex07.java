package days05;

public class Ex07 {

	public static void main(String[] args) {
		
		// =0
		//i sum
		//11 11  12<=10
		//11+=11
		int i=11,sum=0;
		do {
			System.out.printf("%d+",i);
			sum+=i;
			i++;
		} while (i<=10);
		
		
//		while (i<=10) {
//			System.out.printf("%d+",i);
//			sum+=i;
//			i++;
//		}
		System.out.printf("\b=%d",sum);
		
	}

}
