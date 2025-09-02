package days08;
/**
 * @author kim  
 * @date 2025. 8. 27. 오전 11:46:43 
 * @subject   
 * @content 
 */ 
public class Ex03 {

	public static void main(String[] args) {
		//정보처리기사 실기문제
		//1-2+3-4+5-6+7-8+9-10=55
		int i=1,sum=0;
		int ln=10;
		
		while (i<=ln) {
			
			if (i%2==0) {
				System.out.printf(i==ln?"%d":"%d+",i);
				sum-=i;
			} else{
				System.out.printf(i==ln?"%d":"%d-",i);
				sum+=i;
			}
			
			i++;
			
			
			
			//삼항연산자..?
			//i%2!=0?   :  ;
			
			
			
			
		}//while
		
		
		
		
		
		System.out.printf("=%d",sum);
		
		
	}//main

}//class
