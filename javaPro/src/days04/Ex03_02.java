package days04;

/**
 * @author kim  
 * @date 2025. 8. 21. 오전 10:16:40 
 * @subject 논리연산자  
 * @content 1.일반논리연산자 
 * & and 연산자
 *  | or 연산자
 *  ! 부정연산자 not 연산자
 * 			 2.비트논리연산자 
 * &
 * |
 * 베타적 논리 비트 연산자 XOR   ^
 * 틸드 연산자 ~
 *  ~ > & > ^ > |  연산 순위
 * && 논리곱 
 * || 논리합
 */ 
public class Ex03_02 {

	public static void main(String[] args) {
		
		
		//비트연산
		System.out.println(10&3);
		System.out.println(10^3);
		System.out.println(10|3);
		
		// 0000 1010
		// 0000 0011
		
		// 0000 0010
		
		// 0000 1010  배타연산자는 서로 다를때만 참 
		// 0000 0011
		
		// 0000 1001
		
		
		
		// 0000 1010
		// 0000 0011
		
		// 0000 1011
		
		
		
		
		
		// ~ 각 비트를 반전시키는 연산자 0->1 1->0
		System.out.println(~10);//1111 0101
		//0000 1010
		
	}

}
