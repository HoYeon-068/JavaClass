package days04;

/**
 * @author kim  
 * @date 2025. 8. 21. 오전 11:12:19 
 * @subject 비트이동연산자   
 * @content 쉬프트연산자 << >> >>> 
 */ 
public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//0000 1010 왼쪽으로 두칸씩
		//0010 1000 
		
		//0000 1010 오른쪽으로 두칸씩
		//0000 0010 앞이 0이면 0 1이면 1로 채운다
		
		//0000 1010
		//0000 0010 오른쪽으로 두칸 시키고 비어있는 공간은 무조건 0으로 채운다
		
		System.out.println(10 << 2); //40
		System.out.println(10 >> 2); 
		System.out.println(10 >>> 2);
	
		
		int i=10;
		
//		i=i+1;
//		i++;
//		++i;
//		i+=1;//복합대입연산자
		
		i=i+5;
		i+=5;
		
		// 삼항연산자
		// 항 ? 항2 : 항3
		// 조건 ? 결과1 : 결과2  //참이면 1 거짓이면 2
		
		
		
		
	}

}
