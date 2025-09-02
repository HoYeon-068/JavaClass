package days09;

/**
 * @author kim  
 * @date 2025. 8. 28. 오후 2:32:39 
 * @subject 매개변수를 가지고 메서드를 호출하는 방법  
 * @content Call By Name
 * 			Call By VaIue
 *          Call By Reference
 */ 
public class Ex04 {
	

	public static void main(String[] args) {
		// 두 기억공간의 값을 바꾸는 코딩. -> 메서드 선언(호출)
	      int x = 10, y = 20;
	      
	      System.out.printf("1. x=%d, y=%d\n", x, y);
	      
//	      {
//	         int temp = x;
//	         x = y;
//	         y = temp;
//	      }
	      
	      swap(x,y);//call by value
	      //draw() call by name
	      
	      
	      System.out.printf("2. x=%d, y=%d\n", x, y);
		
	      
	}

	public static void swap(int x, int y) {
		// TODO Auto-generated method stub
		
		
		
		int temp;
		
		temp=x;
		x=y;
		y=temp;
		
	}

}
