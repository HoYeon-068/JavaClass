package days08;

import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Random;
import java.util.stream.IntStream;

public class Ex01 {

	public static void main(String[] args) {
//		int index=0;
//		int n;
//		int[] m=new int[10];
//		Boolean flag=false;
//		
//		
//		while (index<m.length) {
//			flag=false;
//			
//			n=(int)(Math.random()*100)+1;
//			
//			for (int i = 0; i < index; i++) {
//				if (m[i]==n) {
//					flag=true;
//					break;
//				}
//			}
//			
//			if(!flag) m[index++]=n;
//			
//			
//		}
//		
		
		//가장 큰 값을 찾아서 출력
		int m[]=
		
		new Random()
		.ints(1,101)
		.distinct()
		.limit(10)
		.toArray();
		
		System.out.println(Arrays.toString(m));
		
		
		System.out.println(Arrays.stream(m).max().getAsInt());
		System.out.println(Arrays.stream(m).min().getAsInt());
		
//		int max=m[0];
//		int min=m[0];
//		int max_index=0,min_index=0;
//		
//		
//		for (int i = 1; i < m.length; i++) {
//			if(max<m[i]) {
//				max=m[i];
//				max_index=i;
//			}else if(min>m[i]) {
//				min=m[i];
//				min_index=i;
//			}
//		}
		
//		System.out.printf("[%d번째]max: %d\n",max_index,max);
//		System.out.printf("[%d번째]min: %d\n",min_index,min);
		
		
//		OptionalInt max=IntStream.of(m).max();
//		System.out.println(max.getAsInt());
		
	}
	
//	public static void main(String[] args) {
//		//순서도
////		int 정수를 1~100까지 중복되지 않게 임의의 수를 10개 채워넣은 배열 m을 선언하세요
//		
////		int[] m=
////		
////		new Random()
////		.ints(1,101)
////		.distinct()
////		.limit(10)
////		.toArray();
//		
//		int[] m=new int[10];
//
//		int i=0;
//		int rnd;
//		boolean flag=false;
//		while (i<m.length) {
//			rnd=(int)(Math.random()*100)+1;
//			
//			for (int j = 0; j < i; j++) {
//				if (m[j]==rnd) {
//					flag=true;
//					break;
//				}
//			}
//			
//			if (!flag) {
//				m[i++]=rnd;
//				System.out.println(Arrays.toString(m));
//			}
//		}
//		
//		
//		//System.out.println(Arrays.toString(m));
//	}

}
