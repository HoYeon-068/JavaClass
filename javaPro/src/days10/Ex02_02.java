package days10;

/**
 * @author kim  
 * @date 2025. 8. 29. 오후 2:07:01 
 * @subject   10진수 정수를 16진수로 출력
 * @content 
 */ 
public class Ex02_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//0 f
//		Integer.toHexString(0);
//		System.out.println(Integer.toBinaryString(10));
		int n=31;
		
		String result=toHexConvert(n);
		System.out.println(result);
		
		
		
	}

private static String toHexConvert(int n) {
		
//		n/2= 저장
//	    n%2= 저장
	    
	    int rest;
	    String hex="";
	    
//	    Integer.toBinaryString(n);//2진수 변환 기능
	    final char[] hexArr = 
	    	{'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
	    
	    while (n!=0) {
	    	rest = n%16;
	    	hex=hexArr[rest]+hex;
//	    	switch (rest) {
//	    	case 10:
//	    		hex='A'+hex;
//	    		break;
//	    	case 11:
//	    		hex='B'+hex;
//	    		break;
//	    	case 12:
//	    		hex='C'+hex;
//	    		break;
//	    	case 13:
//	    		hex='D'+hex;
//	    		break;
//	    	case 14:
//	    		hex='E'+hex;
//	    		break;
//	    	case 15:
//	    		hex='F'+hex;
//	    		break;
//
//			default:
//				hex=rest+hex;
//				break;
//			}
	    	
	    	
	    	n/=16;
	    	
	    	
		}
		
		return String.format("0x%s",hex);
	}

}
