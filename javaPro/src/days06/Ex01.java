package days06;

import java.util.Random;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1~45 임의의 정수 6개 발생 , 중복체크 X
		
		Random random=new Random();
		
		for (int i = 0; i < 6; i++) {
			
			
			System.out.println(random.nextInt(45)+1);
			
		}
		
	}

}
