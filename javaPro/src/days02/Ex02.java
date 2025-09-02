package days02;

/**
 * @author kim  
 * @date 2025. 8. 19. 오전 10:29:15 
 * @subject 기본형 중에 정수 자료형  
 * @content byte(1), short(2), int(4), long(8)
 */

  
public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		byte age;
//		Type mismatch: cannot convert from String to byte
		age = 100;
		System.out.println(age);
		
//		Type mismatch: cannot convert from double to byte
//		age = 20.;
		
		
//		Type mismatch: cannot convert from double to byte
//		age=20.L;
		
//		Type mismatch: cannot convert from double to byte
//		age=20D;
		System.out.println(age);
	}

}
