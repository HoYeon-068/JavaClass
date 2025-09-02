package days09;

/**
 * @author kim  
 * @date 2025. 8. 28. 오후 3:29:59 
 * @subject   재귀 함수
 * @content 	자기 자신을 호출하는 함수
 */ 
public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		disp();
	}

	//재귀 메서드 선언 부분
	//기저조건 X
	private static void disp() {
		// TODO Auto-generated method stub
		System.out.println("> disp() 메서드 호출됨...");
		
		disp();
	}

}
