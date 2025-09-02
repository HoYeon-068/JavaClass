package days05;

/**
 * @author kim  
 * @date 2025. 8. 22. 오후 4:44:14 
 * @subject   가위 바위 보 게임
 * @content 1) 컴퓨터 : 랜덤함수 난수
 *          2) 사용자
 *          1.가위 2.바위 3.보 숫자로
 */ 
public class Ex09 {

	public static void main(String[] args) {
		//자바에서 난수(임의의 수) 발생시키는 코딩
		
		// 1) java.util.Random 클래스
	    // 2) Math.random()
		
		for (int i = 0; i < 10; i++) {
			//0.0에서 1.0 사이의 실수값 돌려줌 
			System.out.println(Math.random());
		}
		
		

	}//main

}//class
