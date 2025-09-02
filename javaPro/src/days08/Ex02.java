package days08;

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*  결재할 때 마다 영수증보면 임의의 숫자 4개가 ****로  출력.
        "7655-****-9234-5677"
        "7655-8988-9234-****"
        "****-8988-9234-5677"
        "7655-8988-****-5677"
      * */
		
		String card ="7655-8988-9234-5677";  
		
		String regex="-";
		String[] cardArr= card.split(regex);
		
		int starIndex=(int)(Math.random()*4);
		
		cardArr[starIndex]="****";
		
		//배열의 각 요소값을 연결할 때 join 메서드 사용
		String result= String.join("-", cardArr);
		System.out.println(result);
//		for (String string : cardArr) {
//			System.out.printf("%s-",string);
//		}
//		System.out.print("\b");
	}

}
