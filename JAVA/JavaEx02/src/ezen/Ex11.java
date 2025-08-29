package ezen;
public class Ex11
{
	public static void main(String[] args)
	{
		// 10번 반복을 하는 while문 예시
		int count = 10;
		while(count > 0) {	// 10, 9, 8, ... ,3 , 2, 1 
			System.out.println(count);
			count--;
		}
		System.out.println("----------");
		
		
		count = 10;
		while(count <= 100) {	// 10, 20, 30, ... ,80, 90, 100
			System.out.println(count);
			count+=10;
		}
		System.out.println("----------");
		
		
		count = 0;
		while(count < 10) {	// 0, 1, 2, ... , 7, 8, 9
			System.out.println(count);
			count++;
		}
		System.out.println("----------");
		
		count = 1;
		int sum = 0;
		while(count <= 10) {	// 1~ 10까지의 합

			System.out.println("현재 숫자 : " + count);
			sum += count;
			System.out.println("현재 총합 : " + sum);
			count++;
		}
		System.out.println("최종 총합 : " + sum);
		System.out.println("----------");
		
		// 1부터 100까지 모든 수의 총합을 구하세요
		count = 1;
		sum = 0;
		while(count <= 100) {	// 1~ 10까지의 합
			sum += count;
			count++;
		}
		System.out.println("최종 총합 : " + sum);
		System.out.println("----------");
		
		
		// 1에서 100까지 정수중, 각각, 홀수의 총합과, 짝수의 총합을 구하세요
		int oddSum = 0;
		int evenSum = 0;
		count = 1;
		
		while (count <= 100) {
			if ((count % 2) == 0) {
				// count가 짝수면 evenSum에 더함
				evenSum += count;
			}
			else {
				// count가 홀수면 oddSum에 더함
				oddSum += count;
			}
			count++;
		}
		System.out.println("짝수의 합 : " + evenSum);
		System.out.println("홀수의 합 : " + oddSum);
		System.out.println("----------");
		
		oddSum = 0;
		evenSum = 0;
		count = 1;
		
		while (count <= 100) { // 1, 3, 5, ... , 97, 98, 99 -> 50번 반복
			oddSum += count;
			count += 2;	// 1에서 2를 증가시켜면 3이됨
		}
		System.out.println("홀수의 합 : " + oddSum);
		System.out.println("----------");
	}
}