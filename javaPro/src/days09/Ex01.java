package days09;

import java.util.Arrays;
import java.util.Random;

/**
 * @author kim  
 * @date 2025. 8. 28. 오전 9:01:49 
 * @subject   메서드 선언 호출
 * @content 
 */ 
public class Ex01 {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] lottos= new int[6];
		
		fillLotto(lottos);
		dispLotto(lottos);
		
//		
//
//		
//
//		
//		boolean flag=false;
//
//
//		while (index<lottos.length) {
//			
//			n=rnd.nextInt(45)+1;
//			System.out.println(">>> "+n);
//			
//			flag=false;
//			for (int i = 0; i < index; i++) {
//				if (lottos[i]==n) {
//					flag=true;
//					break;
//				}
//			}
//			if(!flag) {
//				lottos[index++]=n;
//				System.out.println(Arrays.toString(lottos)+"/"+index);
//			}
//
//			
//		}//while
		
	}//main

	private static void fillLotto(int[] lottos) {
		Random rnd =new Random();
		int index=0;
		int n;
		
		while (index<6) {

			n=rnd.nextInt(45)+1;
			//isDuplicateLotto()
			
			if(!isDuplicateLotto(lottos,n,index)) {
				
				lottos[index++]=n;
			}
			

		}//while
		
	}

	private static boolean isDuplicateLotto(int[] lottos,int n,int index) {
		
		boolean flag=false;
		for (int i = 0; i < index; i++) {
			if (lottos[i]==n) {
				flag=true;
				break;
			}
		}
		return flag;
	}

	
	private static void dispLotto(int[] lottos) {
		for (int a : lottos) {
			System.out.printf("[%02d]",a);
		}
		System.out.println();
	}
	
	
}//class
