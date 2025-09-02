package days09;
/**
 * @author kim  
 * @date 2025. 8. 28. 오후 4:20:03 
 * @subject   
 * @content 
 */ 
public class Ex05_04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//누승 ==  2^3=2*2*2
		//power==
//		System.out.println(Math.pow(2,3));
		
//		double result=pow(2,-3);
		double result=recursivePow(2,-5);
		
		
		
		System.out.println(result);
		
	}//main

	private static double recursivePow(double b, double e) {
		// TODO Auto-generated method stub
		
		if (e==-1||e==1) return e<0?1/b:b;
		else return (e<0?1/b:b)*recursivePow(b,e<0?e+1:e-1);
		
	} 

	private static double pow(double b, double p) {
		// TODO Auto-generated method stub
		
		
		double result=1;
		double e=p; //-3
//		p= p>0?p:-1*p;
		p=Math.abs(p);
		
		for (int i = 1; i <=p; i++) {
			result*= b;
		}
		
		return e>0? result:1/result;
		

	}

	
}//class
