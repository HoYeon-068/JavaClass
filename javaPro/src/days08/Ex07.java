package days08;

import com.util.Graphic2D;

/**
 * @author kim  
 * @date 2025. 8. 27. 오후 3:19:26 
 * @subject   메소드(함수)
 * @content 반복되는 코딩을 찾아서 별도로 묶어서 필요할 때 마다 불러서 사용할 수 있도록 하는것을 함수
 * [접] [기] [반환값 자료형] 함수명
 */ 
public class Ex07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("---------------"); 
		Graphic2D.drawLine(50);
		System.out.println(" 부서명  : 사원명 ");
		//System.out.println("---------------");
		Graphic2D.drawLine(30,'$');
		System.out.println(" 영업부  : 이나영 ");
		System.out.println(" 총무부  : 김수진 ");
		System.out.println(" 자재부  : 장소예 ");
		System.out.println(" 기획부  : 최현아 ");
		//System.out.println("---------------"); 
		Graphic2D.drawLine();
	}//main
	
	//선 긋는 기능
	//매개변수 x
	//리턴값 X
	//오버로딩
//	public static void drawLine() {
//		System.out.println("---------------"); 
//	}
//	//Duplicate method drawLine() in type Ex07
//	public static void drawLine(int n) {
//		for (int i = 1; i <= n; i++) {
//			System.out.print("-");
//		}
//		System.out.println(); 
//	}
//	public static void drawLine(int n,char style) {
//		for (int i = 1; i <= n; i++) {
//			System.out.print(style);
//		}
//		System.out.println();
//		
//	}
	

}//class
