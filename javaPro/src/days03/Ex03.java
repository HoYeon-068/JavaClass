package days03;

/**
 * @author kim  
 * @date 2025. 8. 20. 오전 11:36:29 
 * @subject 대문자 => 소문자 변환  
 * @content 소문자 => 대문자 변환
 * 			32 차이
 */ 
public class Ex03 {

	public static void main(String[] args) {
		// 'A' -> 문자코드표 65(10진수) 2진수로 변환
		// char 정수계열에 포함
		
		//대문자 +32 = 소문자
		//소문자 -32 = 대문자
		System.out.println('A'+32);
		System.out.println('a'-32);
		System.out.println('a'-'A');
	}

}
