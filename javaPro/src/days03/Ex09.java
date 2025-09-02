package days03;

public class Ex09 {

	public static void main(String[] args) {
		
		//오버 언더 플로우 설명
//		int a= Integer.MAX_VALUE;
//		
//		a = a+5; //오버플로우
		
//		int a = Integer.MIN_VALUE;
//		a=a-1;
//		System.out.println(a);
		
		int i=Integer.MAX_VALUE;
		int j=100;
		long k=i+(long)j;
		
		System.out.printf("%d + %d = %d \n",i,j,k);
		
	}
}
