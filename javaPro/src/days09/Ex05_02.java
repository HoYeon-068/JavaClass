package days09;

public class Ex05_02 {

	public static void main(String[] args) {
	      int n = 15;
//	      int result = sum( n );
	      int result = recursiveSum( n );
	      System.out.printf("1~%d까지의 합: %d\n", n, result);
	   }

	   private static int recursiveSum(int n) {
		 
		   if (n==1) {
			return 1;
		} else {
			return n+recursiveSum(n-1);
		}
	}

	   private static int sum(int n) {
	      int result = 0;
	      for (int i = 1; i <= n; i++) {
	         result += i;
	      }
	      return result;
	   } 
}
