package days10;

import java.util.Date;
import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* [주민등록번호]
		 * 1. Resident Registration Number, RRN
		 * 2. ㄱㄴㄷㄹㅁㅂ - ㅅㅇㅈㅊㅋㅌㅍ
		 *    1) ㄱㄴㄷㄹㅁㅂ  생년월일
		 *    2) ㅅ - 18세기, 19세기, 20세기    성별
		 *    
		 *    3) ㅇㅈ - 출생등록지
		 *       ㅊㅋ - 읍,동,면 주민센터 
		 *    4) ㅌ - 주민센터 등록 순번   
		 *    5) ㅍ - 검증번호
		 *    ㅍ = 11-{(2×ㄱ+3×ㄴ+4×ㄷ+5×ㄹ+6×ㅁ+7×ㅂ+8×ㅅ+9×ㅇ+2×ㅈ+3×ㅊ+4×ㅋ+5×ㅌ) mod 11}

			              즉, 소괄호 안에 있는 것을 계산한 값을 11로 나눠서 나온 나머지를 11에서 뺀 값이 ㅍ이다. (단, 10은 0, 11은 1로 표기한다.)
		 * */


		Scanner scanner=new Scanner(System.in);
		String rrn=getRrn(scanner);
		System.out.println(rrn);
//		//1 주민등록번호 -> 성별체크
//		boolean gender=getGender(rrn);//남자 true 여자 false
//		System.out.println(gender?"남자":"여자");
//		//2 18세기,19세기,20세기 체크
//		int century=getCentury(rrn);
//		System.out.println(century);
//		//3 내국인 외국인
//		boolean nationality=getNationality(rrn);
//		System.out.println(nationality?"Koreans":"Foreigners");
//		//4 생년월일 100412-3700001
//		//"2010년 4월 12일" 반환
		//5. 주민등록번호 -> 나이
		//한국나이 = 올해년도 - 생일년도 +1;
		//만 나이 = 올해년도 - 생일년도 (생일이 지나면 1+)
		//	    = 한국나이 (생일이 지나지않으면-1);
		
//		String birthday=getBirthday(rrn);
//		System.out.println(birthday);
		
		//세는 나이
		int age=getCountingAge(rrn);
		System.out.println(">세는 나이:"+age);
		
		//만 나이
		age=getAmericanAge(rrn);
		System.out.println(">만 나이:"+age);
		
	}//main
	
	private static boolean isBeforeBirthday(String rrn) {
      // 생일의 월/일
      int birthMonth = Integer.parseInt( rrn.substring(2, 4) );// 04
      int birthDay = Integer.parseInt( rrn.substring(4, 6) );  // 12
      
      // 오늘날짜의 월/일
      Date today = new Date(); 
      int todayMonth = today.getMonth() + 1; 
      int todayDay = today.getDate();
      
      if(  birthMonth < todayMonth || 
         ( birthMonth == todayMonth  && birthDay < todayDay ) )
           return true;
      else
           return false;
   }
	
	
	private static int getAmericanAge(String rrn) {
		// TODO Auto-generated method stub
		//만나이 = 한국나이+ (생일이지나지않으면 -1)
		Date today=new Date();
		
		int curMonth=today.getMonth()+1;
		int curDay=today.getDate();
		
		int month=Integer.parseInt(rrn.substring(2,4));//04
		int day=Integer.parseInt(rrn.substring(4,6));//12
		
		
		
		
		int age=getCountingAge(rrn) + (isBeforeBirthday(rrn)?-1:0);
		
		return age;
	}

	private static int getCountingAge(String rrn) {
		// TODO Auto-generated method stub
		
		Date today=new Date();
		
		int 생일년도=getCentury(rrn)+Integer.parseInt(rrn.substring(0,2));
		int 올해년도=today.getYear()+1900;//2025;
		
		
		return 올해년도-생일년도+1;
	}

	private static String getBirthday(String rrn) {
		
		int year=getCentury(rrn)+Integer.parseInt(rrn.substring(0,2)); //10
		int month=Integer.parseInt(rrn.substring(2,4));//04
		int day=Integer.parseInt(rrn.substring(4,6));//12
		
		
//		String birthday=""+getCentury(rrn)/100;
//		birthdayStr="\""+birthdayStr.substring(0,2)+year+"년 "+month+"월 "+day+"일"+"\"";
//		System.out.printf("%d년 %d월 %d일",year,month,day);
		
		
		return String.format("%d년 %d월 %d일",year,month,day);
	}

	private static boolean getNationality(String rrn) {
		// TODO Auto-generated method stub
		char gender=rrn.charAt(7);
		
		switch (gender) {
		case '5':case '6':case '7':case '8':
			return false;

		default:
			return true;
		}
	}
	
	private static int getCentury(String rrn) {
		// TODO Auto-generated method stub
		
		//18 98   19/ 12 56   20/ 34 78
		
		char gender=rrn.charAt(7);
		
		switch (gender) {
		case '9':case '0':
			return 1800;
		case '1':case '2':case '5':case '6':
			return 1900;

		default:
			return 2000;
		}
	}
	//"123456-1234567"
	// 830412-2700001
	// 830412-1700001
	private static boolean getGender(String rrn) {
		
		char gender=rrn.charAt(7);//문자
		
//		switch (gender) {//48 숫자문자(char) - 48('0') 하면 정수가 제대로 나옴
//		case '1':case '3':case '5':case '7':case '9':
//			return true;
//			//Unreachable code
//
//		default:
//			return false;
//		}
		
		return (gender-'0')%2==1?true:false;
		
	}

	private static String getRrn(Scanner scanner) {
//		String regex = "^(\\d{2})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])-(?:[1-4]|[5-8])\\d{6}$";
		String regex = "^(\\d{6}-[0-9]{7})$";
	
		String rrn;
		
		do {
			System.out.print("> 주민등록번호 14자리 입력 : ");
			rrn=scanner.next();
		} while (!rrn.matches(regex));
		
		return rrn;
	}

}
