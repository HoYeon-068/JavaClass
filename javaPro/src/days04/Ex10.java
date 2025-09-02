package days04;

/**
 * @author kim  
 * @date 2025. 8. 21. 오후 3:30:49 
 * @subject   
 * @content 
 */ 
public class Ex10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=10,y=20;
		
		System.out.printf("1. x=%d, y=%d\n",x,y);
		
		{
			int temp=x;
			x=y;
			y=temp;
			
		}
		
		System.out.printf("2. x=%d, y=%d\n",x,y);
	}

}
