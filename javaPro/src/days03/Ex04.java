package days03;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 20. 오전 11:44:20 
 * @subject BufferReader 클래스  
 * @content Scanner 클래스
 */ 
public class Ex04 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("> 이름 입력: "); 
		String name = scanner.nextLine();
		
		System.out.printf("이름 : %s\n",name);
	}

}
