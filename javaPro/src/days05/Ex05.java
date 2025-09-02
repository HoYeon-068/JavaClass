package days05;

import java.util.Iterator;

/**
 * @author kim  
 * @date 2025. 8. 22. 오후 12:42:07 
 * @subject 1에서 10까지  합   
 * @content 1)마지막 10 뒤에 + 는 제거
 * 			2)짝수의 합 출력 30
 */ 
public class Ex05 {

	public static void main(String[] args) {
		int sum=0;
		for (int i = 1; i <= 10; i++) {
			if (i%2==0) continue;
			System.out.printf("%d+",i);
			sum+=i;
		}
		System.out.printf("\b=%d",sum);
	}

	//	public static void main(String[] args) {
	//		int sum = 0;
	//	      for (int i = 1; i <= 10 ; i+=2) {//중요 이거 i+=2 넣어서 풀기
	//	    	  
	//				System.out.printf("%d+", i);
	//	 	         sum += i;
	//	      }//for
	//	      System.out.printf("\b=%d\n", sum);
	//	}



	//	public static void main(String[] args) {
	//		// TODO Auto-generated method stub
	//		int sum=0;
	//		
	//		for (int i = 1; i <= 10; i++) {
	//			sum+=i;
	//			System.out.printf(i==10?"%d":"%d+",i);
	//		}
	//		System.out.printf("=%d\n",sum);
	//		
	//		
	//		sum=0;
	//		for (int i = 1; i <= 10; i++) {
	//
	//			if (i%2==0) {
	//				sum+=i;
	//				System.out.printf(i==10?"%d":"%d+",i);
	//			}
	//		}
	//		System.out.printf("=%d\n",sum);
	//		
	//		int sum = 0;
	//	      for (int i = 1; i <= 10 ; i++) {
	//	    	  if (i%2==1) {
	//	    		  if (i==9) {
	//	    			  System.out.printf("%d", i);
	//				} else {
	//					System.out.printf("%d+", i);
	//				}
	//	    		 
	//	 	         sum += i;
	//			}//if
	//	      }//for
	//	      System.out.printf("=%d\n", sum);
	//	}

}
