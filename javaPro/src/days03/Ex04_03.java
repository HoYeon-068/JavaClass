 package days03;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 20. 오전 11:44:20 
 * @subject BufferReader 클래스  
 * @content Scanner 클래스
 */ 
public class Ex04_03 {

	public static void main(String[] args) {
		String name;
		int kor, eng, mat;
		
		Scanner scanner = new Scanner(System.in);
		String pattern=",";
		scanner.useDelimiter(pattern);
	      //홍길동,98,78,67
	      System.out.print("  > 이름_국어_영어_수학 입력: ");
	      name=scanner.next();
	      kor=scanner.nextInt();
	      eng=scanner.nextInt();
	      mat=scanner.nextInt();
	      
	      System.out.printf("이름: \"%s\"\n"
	            + "  국어: %d\n"
	            + "  영어: %d\n"
	            + "  수학: %d\n" , name, kor, eng, mat);
	}

}
