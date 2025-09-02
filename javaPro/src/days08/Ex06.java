package days08;

import java.util.Iterator;

/**
 * @author kim  
 * @date 2025. 8. 27. 오후 2:33:12 
 * @subject   
 * @content 
 */ 
public class Ex06 {

	public static void main(String[] args) {
		//정보처리 기사 실기
		//피보나치 수열
		//항의 개수가 10개가 될때 의 합
		//1+1+2+3+5+8...
		
		int firstTerm=1;
		int secondTerm=1;
		int nextTerm;
		int sum=firstTerm+secondTerm;
		System.out.print("1+1+");
		
		int termLength=2;
		
		
		while (termLength<10) {
			
			nextTerm=firstTerm+secondTerm;
			System.out.printf("%d+",nextTerm);
			sum+=nextTerm;
			
			
			firstTerm=secondTerm;
			secondTerm=nextTerm;
			
			termLength++;
		}
		
		System.out.printf("\b=%d",sum);
		
//		for (int i = 3; i <= 10; i++) {
//			
//		}
		
	}

}
