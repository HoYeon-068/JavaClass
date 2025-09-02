package days05;

/**
 * @author kim  
 * @date 2025. 8. 22. 오후 3:06:36 
 * @subject   
 * @content 
 */ 
public class Ex06_03 {

	public static void main(String[] args) {
		
		// i  sum    i++ <= 3
		// 1   1      1 <=3  T  
		// 2   3      2 <=3  T  
		// 3   6      3 <=3  T  
		// 4          4 <=3  F
		
		//1+2+3+=6
		
		
	      int i=1;
	      int sum = 0; 
	      while (i++<=3) {
	         System.out.printf("%d+", i);
	         sum += i;
	      }// while 
	      System.out.printf("\b=%d", sum);
	}//main

}//class
