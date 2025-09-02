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
 * && 논리곱 
 * || 논리합
 */ 
public class Ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//연산자 우선순위 ! > && > ||  꼭 암기
		
//		int i =100;
////The operator ! is undefined for the argument type(s) int
//		System.out.println(!i);
		
		//부정연산자 
		System.out.println(!true);
		boolean b=false;
		System.out.println(!b);
		System.out.println(!!b);
		
		System.out.println("-".repeat(50));
		
		//둘 다 참일때만 true 
		//3*2+4*2
		System.out.println(4>2 && 10<12);
		System.out.println(4>2 && 10>12);
		System.out.println(4<2 && 10<12); //앞에가 거짓이면 뒤에를 연산 안함
		System.out.println(4<2 && 10>12);
		
		//일반논리 or 연산자
		System.out.println(4>2 || 10<12);
		System.out.println(4>2 || 10>12);
		System.out.println(4<2 || 10<12);
		System.out.println(4<2 || 10>12);
		
		
		
		
	}

}
