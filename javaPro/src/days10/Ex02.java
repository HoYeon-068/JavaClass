package days10;

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		
		String result=toBinaryConvert(n);
		
//		System.out.println(result.length());
		
		System.out.printf("%d - %s",n,result);
	}

	private static String toBinaryConvert(int n) {
		
//		n/2= 저장
//	    n%2= 저장
	    
	    int rest;
	    String binary="";
	    
//	    Integer.toBinaryString(n);//2진수 변환 기능
	    
	    while (n!=0) {
	    	rest = n%2;
	    	n/=2;
	    	
	    	binary=rest+binary;
		}
		
		return String.format("%s%s","0".repeat(8-binary.length()) ,binary);
	}

}
