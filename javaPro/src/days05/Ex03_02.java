package days05;

import java.util.Iterator;

/**
 * @author kim  
 * @date 2025. 8. 22. 오전 11:46:57 
 * @subject   
 * @content 
 */ 
public class Ex03_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		for (int i = 0; i < 10; i++) {
//			System.out.printf("%d. 지영주\n",i);
//		}
		
		int sum=0;
		for (int i = 0; i < 10; i++) {
			System.out.printf("%d+\n",i);
			sum+=i;
		}
		System.out.printf("총점 : %d",sum);
	}

}
