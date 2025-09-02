package days07;

public class Ex05_02 {

	public static void main(String[] args) {
		//		//가로 구구단
		//		for (int dan = 2; dan <= 9; dan++) {
		////			System.out.printf("[%d단]: ",dan);
		//			for (int i = 1; i <= 9; i++) {
		//				System.out.printf("%d*%d=%02d ",dan,i,dan*i);
		//			}
		//			System.out.println();
		//		}

		//세로로 구구단 출력
		for (int i = 1; i <= 9; i++) {
			for (int dan = 2; dan <= 9; dan++) {
				System.out.printf("%d*%d=%02d ",dan,i,dan*i);
			}
			System.out.println();
		}
	}

}
