package days04;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 21. 오전 9:33:11 
 * @subject Scanner 예제  
 * @content 
 */ 
public class Ex01_03 {

	public static void main(String[] args) {
		
//		Date now = new Date();
		
		// TODO Auto-generated method stub
//		String input = "1fish        2   fish    red fish blue fish";
		String input = "1fish 2fish red fish blue fish";
		String pat="\\s*fish\\s*";
		
		
		//regx 정규표현식
		// \\s 공백 
		// * fish 앞에
		Scanner s = new Scanner(input).useDelimiter(pat);
		System.out.println(s.nextInt());
		System.out.println(s.nextInt());
		System.out.println(s.next());
		System.out.println(s.next());
		s.close();
	}

}
