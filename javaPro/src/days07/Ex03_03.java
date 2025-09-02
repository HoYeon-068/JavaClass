package days07;

import java.io.IOException;

public class Ex03_03 {

	public static void main(String[] args) throws IOException {
		
		//5라인 출력 후 아무키나 누르면 계속합니다.(엔터)
		
		for (int i = 0,count=1; i < 256; i++,count++) {
			System.out.printf("[%c]",i);
			
			
			
			if (count%10==0) {
				System.out.println();
				count=0;
			}
			
			if(i%50==49)
			{
				System.out.println(">엔터치면 계속합니다.");
				System.in.read();
				System.in.skip(System.in.available());
			}
			
			
		}

	}

}
