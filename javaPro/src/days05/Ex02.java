package days05;

import java.util.Scanner;

public class Ex02 {

	//	public static void main(String[] args) {
	//		// TODO Auto-generated method stub
	//		int score=0;
	//		char grade='가';
	//
	//		Scanner sc =new Scanner(System.in);
	//
	//		System.out.print("점수입력 : ");
	//		score=sc.nextInt();
	//
	//
	//		switch (score/10) {
	//		case 10:
	//			System.out.println("수");
	//			break;
	//		case 9:
	//			System.out.println("수");
	//			break;
	//		case 8:
	//			System.out.println("우");
	//			break;
	//		case 7:
	//			System.out.println("미");
	//			break;
	//		case 6:
	//			System.out.println("양");
	//			break;
	//
	//		default:
	//			System.out.println("가");
	//			break;
	//		}
	//	}

	public static void main(String[] args) {
		 int score;

	      @SuppressWarnings("resource")
	      Scanner scanner = new Scanner(System.in);

	      System.out.print("> 국어 점수(score) 입력 ? ");

	      if ( !scanner.hasNextInt() ) {
	         System.out.println("[알림] 점수 0~100 !!!"); 
	         return ;
	      }

	      // 87
	      score = scanner.nextInt();
	      char grade = '가';
	      
	      // 
	      switch (   0<=score && score <=100 ? 1 : 0   ) {
	      case 1:
	         switch (score/10) {
	         case 10:            
	         case 9:
	            grade = '수';
	            break;
	         case 8:            
	            grade = '우';
	            break;
	         case 7:
	            grade = '미';
	            break;
	         case 6:
	            grade = '양';
	            break;
	         default:
	            grade = '가';
	            break;
	         }
	         System.out.printf("%d점은 '%c'입니다.", score, grade);
	         break; 
	      default:
	         System.out.println("[알림] 점수 0~100 !!!");
	         break;
	      }
	          
		
		
	}
}
