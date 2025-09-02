package days08;

public class Ex02_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String rrn = "830412-1700001";
		
		//[2] 출력) 830412-1******
		
//		String regex="-";
//		String rrnArr[]=
//		rrn.split(regex);
//		
//		rrnArr[1]="*".repeat(7);
//		
//		System.out.println(String.join(regex, rrnArr));
//		System.out.println(String.join(regex, rrnArr));
		
		
//		String rrnArr[]=
//		rrn.split("-");
//		rrnArr[1]=rrnArr[1].charAt(0)+"*".repeat(6);
//		
//		System.out.println(String.join("-", rrnArr));
		
		//[3]출력) 830412-1****** subString()메서드
		
		System.out.println(rrn.substring(7));//엔드 값을 안주면 그냥 끝까지 짤라온다는
		System.out.println(rrn.substring(0,8)+"*".repeat(6));
		
		int year=Integer.parseInt(rrn.substring(0,2));
		int month=Integer.parseInt(rrn.substring(2,4));
		int day=Integer.parseInt(rrn.substring(2,4));
		
		
		System.out.printf("생년월일: %d년 %02d월 %d일",year,month,day);
		
	}

}
