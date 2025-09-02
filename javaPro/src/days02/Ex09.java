package days02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author kim  
 * @date 2025. 8. 19. 오후 3:06:11 
 * @subject 문자열 기본타입 변환  
 * @content 키보드로 부터 값을 입력받아 처리 
 */ 

public class Ex09 {

	public static void main(String[] args) throws IOException {
		
//		 java.io.BufferedReader br = 
//	             new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
//		 
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
//		String inputData = br.readLine();
		
		System.out.print("이름을 입력하세요 : ");
		
//		Unhandled exception type IOException	
		
		String name = br.readLine();
		System.out.println("이름은 \""+name+"\""
				+ "이다.");
		
		
	}

}
