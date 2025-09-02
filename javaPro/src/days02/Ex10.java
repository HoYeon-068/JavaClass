package days02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author kim  
 * @date 2025. 8. 19. 오후 4:05:22 
 * @subject 이름을 키보드로부터 입력받아서 출력  
 * @content 
 * 					입력형식)
 *               > 이름입력 ?
 * 					출력형식)
 *                이름 : 홍길동
 *                
 */ 
public class Ex10 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("> 이름입력 ?");
		String name=br.readLine();
		
		System.out.println("이름 : "+name);
	}
}
