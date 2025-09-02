package days08;

public class Ex03_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//정보처리기사 실기문제
				//1-2+3-4+5-6+7-8+9-10=55
				int i=1,sum=0;
				int ln=10;
				boolean sw = false;
				
				while (i<=ln) {
//					if (sw==true) {
//						System.out.printf(i==ln?"%d":"%d+",i);
//						sum-=i;
//						sw=false;
//					} else{
//						System.out.printf(i==ln?"%d":"%d-",i);
//						sum+=i;
//						sw=true;
//					}
					System.out.printf(sw?"%d+":"%d-",i);
					sum+=sw?-i:i;
					sw = !sw;
					i++;
					
					
					
					//삼항연산자..?
					//i%2!=0?   :  ;
					
					
					
					
				}//while
				
				
				
				
				
				System.out.printf("=%d",sum);
		
		
		
	}

}
