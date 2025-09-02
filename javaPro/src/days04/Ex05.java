package days04;

/**
 * @author kim  
 * @date 2025. 8. 21. 오전 11:39:33 
 * @subject  삼항연산자 
 * @content 
 */ 
public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x=30,y;
		
//		y=x>5?100+x:100-x;
		
		y = ( x > 5 ? ( x < 10 ? 1 : 2 ) : 200 );
		
		
		
		System.out.println(y);
	}

}
