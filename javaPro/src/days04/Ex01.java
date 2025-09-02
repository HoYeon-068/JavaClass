package days04;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		
		
		//이름 학점 키
		
		String name;
		
		
		char grade;
		
		double cm;
		
		//김호연 A 166.661
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print(">이름 학점 키 입력 : ");
		name = scanner.next();
		grade= scanner.next().charAt(0);
		cm= scanner.nextDouble();
		
		System.out.printf("%s %s %.2f",name,grade,cm);
		
		
		scanner.close();
		
		
		
		
	}

}
