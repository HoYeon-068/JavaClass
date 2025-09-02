package days07;

public class Ex05_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//2 3 4단 
		//5 6 7단
		//8 9단

		OUT: //이름은 마음대로
		for (int k = 1; k <= 3; k++) {
			for (int i = 1; i <= 9; i++) {
				for (int j = 3*k-1; j <= 3*k-1+2; j++) {
					if (j==10) break OUT;
					
					System.out.printf("%d*%d=%02d ",j,i,i*j);
				}
				System.out.println();
			}
			System.out.println();
		}
		
	}

}
