package days03;

import java.util.Calendar;

public class Ex01_02 {

	public static void main(String[] args) {
		
//		[1]
//		Calendar c = Calendar.getInstance();//날짜와 시간정보 저장한 개체
//		
//		
//		String s = String.format("Duke's Birthday: %1$tm %1$te,%1$tY", c);
//		
//		System.out.println(s);
		
		Calendar c = Calendar.getInstance();//날짜와 시간정보 저장한 개체
		
		
//		String s = String.format(, c);
		
//		System.out.printf("Duke's Birthday: %1$tm %1$te,%1$tY",c);
		
		
//		 %[argument_index$][flags][width][.precision]conversion
		String name = "kenik";
		char grade = 'a';
		int score = 10;
		
		int no=1;//5000
		
		double avg=23.336333333333;

		long money=89100433;
		System.out.printf("%,d\n",money);//3자리 마다 ,
		
		
		System.out.println("-".repeat(50));
		System.out.printf("%d\n",100);
		System.out.printf("%(d\n",-100);
		
		System.out.println("-".repeat(50));
		System.out.printf("[%f]\n",avg);
		System.out.printf("[%20f]\n",avg);
		System.out.printf("[%20.2f]\n",avg);
		System.out.printf("[%.2f]\n",avg);//소수점 2자리 출력(반올림)
		System.out.printf("[%e]\n",avg);
		System.out.printf("[%E]\n",avg);
		System.out.printf("[%g]\n",avg);
		System.out.printf("[%G]\n",avg);
		System.out.println("-".repeat(50));

		
		System.out.println("-".repeat(50));
		System.out.printf("[%04d]\n",score);//4자리의 수 공백은 0으로 채운다
		System.out.println("-".repeat(50));
		
		System.out.println("-".repeat(50));
		System.out.printf("[%d]\n",score); 
		System.out.printf("[%10d]\n",score); //우측 정렬칸
		System.out.printf("[%010d]\n",score); //우측 정렬칸 공백을 0으로 채워준다
		System.out.printf("[%-10d]\n",score); //좌측 정렬
		System.out.println("-".repeat(50));
		
		
		System.out.printf("%1$s(%1$S)\n",name);
		System.out.printf("%1$c(%1$C)\n",grade);
		System.out.println("-".repeat(50));
		System.out.printf("%d\n",score);  
		System.out.printf("%#o\n",score);
		System.out.printf("%1$#x(%1$#X)\n",score);  
		System.out.println("-".repeat(50));
		
	}

}
