package days07;

import java.io.IOException;
import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) throws IOException {
		
		char ch;
		System.out.print(">한 문자 입력 ? ");
		int input=System.in.read();
		ch=(char)input;
		System.out.println(ch);
		
//		System.in.read();//13번 읽어서 버린다
//		System.in.read();//10번 읽어서 버린다
		System.in.skip(System.in.available());
		
		System.out.print(">한 문자 입력 ? ");
		input=System.in.read();
		ch=(char)input;
		System.out.println(ch);
		
		//처음 System.in.read()을 사용할 때 마지막에 값이 남아있어서
		//두번째 System.in.read()는 그 값을 가져오는게 아닐까.. 정확하진 않지만 그렇게 생각이 듭니다
		
//		  Scanner scanner = new Scanner(System.in);      
//	      System.out.print("> 한 문자 입력 ? ");      
//	      String input = scanner.next();
//	      char ch = input.charAt(0);      
//	      System.out.printf( "%d", (int)ch );

		
	}//main
}//class
