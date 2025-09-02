package days07;

import java.util.Arrays;
import java.util.Random;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		Random rnd =new Random();

		int[] lottos= new int[6];

		int n;
		int index=0;
		boolean flag=false;

		//		n=rnd.nextInt(45)+1;
		//		lottos[index++]=n;
		//		System.out.println(Arrays.toString(lottos)+"/"+index);
		//		
		//		
		//		//Duplicate local variable n
		//		n=rnd.nextInt(45)+1;
		//		lottos[index++]=n;
		//		System.out.println(Arrays.toString(lottos)+"/"+index);


		//		System.out.println(num);



		while (index<lottos.length) {
			
			n=rnd.nextInt(45)+1;
			System.out.println(">>> "+n);
			
			flag=false;
			for (int i = 0; i < index; i++) {
				if (lottos[i]==n) {
					flag=true;
					break;
				}
			}
			if(!flag) {
				lottos[index++]=n;
				System.out.println(Arrays.toString(lottos)+"/"+index);
			}

			
			
			
		}//while

	}

}
