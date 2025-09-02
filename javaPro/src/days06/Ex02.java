package days06;

import java.util.Scanner;

/**
 * @author kim  
 * @date 2025. 8. 25. 오전 11:44:04 
 * @subject   가위 바위 보
 * @content 
 */ 
public class Ex02 {

	public static void main(String[] args) {
		
		//여기에서 입력잘못하면 알려주고 끝내지말고 다시 입력 반복 do while
		//3번(까지..?) 틀리면 입력 막기
		
		int com,user;
		
		com=(int)(Math.random()*3)+1;
		
		Scanner scanner =new Scanner(System.in);
		
		String regex = "[1-3]";
		
		
		
			System.out.print("> user 가위(1) 바위(2) 보(3) 선택 ?");
			
			String input=scanner.next();
			
			
		      if( input.matches(regex) ) {
		         user = Integer.parseInt(input);
		         System.out.printf("> user=%d\n", user);
		      }else {
		         System.out.println("입력잘못!!");
		         return ;
		      }
		
		
		
		
		
		
		
		
//		
//		System.out.printf("> com=%d, user=%d\n",com,user);
//		
//		switch (com-user) {
//		case 0:
//			System.out.println("무승부");
//			break;
//		case 1:case -2:
//			System.out.println("컴퓨터 승리");
//			break;
//		case -1:case 2:
//			System.out.println("사용자 승리");
//			break;
//		}
//		
		
	}

}
