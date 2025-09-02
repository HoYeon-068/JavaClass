package days02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author kim  
 * @date 2025. 8. 19. 오후 5:21:24 
 * @subject [문제] 키보드로 부터   
 * @content      이름, 국어,영어,수학 점수를 입력받아서 -> 변수 선언
 * 				 총점 계산, 평균 계산 -> 변수 선언
 * 				 출력형식)
 * 				 홍길동   90 89 100 279 9X.XX
 * 				 
 * 				 국,영,수 자료형 byte
 * 				 총점 자료형은 short
 * 			     평균 double
 */


public class Ex13 {

	public static void main(String[] args) throws IOException {
		
		String name;
		byte korean,english,math;
		short total;
		double avg;
		
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("1. 이름 입력 ?");
		name=br.readLine();
		
		System.out.print("2. 국어점수 입력 ?");
		korean=Byte.parseByte(br.readLine());
		
		System.out.print("3. 영어점수 입력 ?");
		english=Byte.parseByte(br.readLine());
		
		System.out.print("4. 수학점수 입력 ?");
		math=Byte.parseByte(br.readLine());
		
		total=(short)(korean+english+math);
		avg=(double)total/3;
		
		
		System.out.println(""+name+"   "+korean+" "+english+" "+math+" "+total+" "+avg);
	}

}
