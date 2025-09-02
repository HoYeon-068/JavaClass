package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex01 {

	public static void main(String[] args) throws IOException {
		
		String name;
		
		byte kor,eng,mat;
		// <<<<- 연산순서 대입 연산자
		kor=eng=mat=0;
		// ->>>>>> 연산 순서
		//3+5+4+2
		short tot=0;
		double avg=0; //자동형변환
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
//		1.이름
//		2.국어
//		3.영어
//		4.수학
	   	 System.out.print("> 이름 입력: "); 
	   	 name = br.readLine();
	   	 
	   	 //Type mismatch: cannot convert from String to byte
		 System.out.print("> 국어 입력: "); 
		 kor = Byte.parseByte(br.readLine()); 
		 
		 
		 System.out.print("> 영어 입력: "); 
		 eng = Byte.parseByte(br.readLine()); 
		 
		 System.out.print("> 수학 입력: "); 
		 mat = Byte.parseByte(br.readLine()); 
		 
		 
		  
		
//		5.총점,평균 계산
//		 Type mismatch: cannot convert from int to short
		 tot=(short) (kor+eng+mat);
		 avg=(double)tot/3;
		 
//		6.출력
		System.out.printf("이름: \"%s\"\n"
				+ "  국어: %d\n"
				+ "  영어: %d\n"
				+ "  수학: %d\n"
				+ "  총점: %d\n"
				+ "  평균: %.2f",name,kor,eng,mat,tot,avg);
		
		//Name cannot be resolved to a variable
		
	}

}
