package ezen;
public class Ex01
{
	public static void main(String[] args)
	{
		// for문
		/*
			for(1. 조건을 확인하는데 사용할 변수 선언 = 초기화; 2. 반복 여부를 확인할 조건문 작성; 3. 변수의 값을 변화하는 식)
			{
				반복 조건을 만족할때 수행할 내용
			}
		*/
		int number;
		
		for(number = 0; number < 10; number++) {
			System.out.println(number);
		}
		System.out.println("----------");
		
		// System.out.println(number); number 변수는 for문의 코드블럭 내부에 존재하는 지역변수
		
		
		// for문의 조건들을 작성하지 않으면 멈추지 않는다
		/*
		for(;;) {
			System.out.println("for문이 실행되고 있습니다");
			// 멈추지 않고 무한으로 작동됨
		}
		*/
		
		
		// 1부터 10까지 정수를 출력
		for(int i = 1; i <= 10; i++)
		{
			System.out.println(i);
		}
		System.out.println("----------");
		
		
		// 10부터 1까지 정수를 출력
		for(int i = 10; i >= 1; i--)
		{
			System.out.println(i);
		}
		System.out.println("----------");
		
		// 1부터 10까지 정수의 총 합을 구하세요
		int sum = 0;
		for(int i = 1; i <= 10; i++)
		{
			sum+=i;
		}
		System.out.println("1부터 10까지 정수의 총합 : " + sum);
		System.out.println("----------");
		
		//구구단 2단을 출력하세요
		int firstDigit = 2;
		for(int secondDigit = 1; secondDigit <= 9; secondDigit++)
		{
			System.out.println(firstDigit + " × " + secondDigit + " = " + (firstDigit * secondDigit) );
		}
		System.out.println("----------");
		
		
		// 1에서 100까지 정수중 홀수의 합과 짝수의 합을 구하세요
		int evenSum = 0;
		int oddSum = 0;
		
		for(int a = 1; a <= 100; a++)
		{
			if((a % 2) == 0)
			{
				evenSum += a;
			}
			else
			{
				oddSum += a;
			}
		}
		System.out.println("1부터 100까지 홀수 총합 : " + oddSum);
		System.out.println("1부터 100까지 짝수 총합 : " + evenSum);
		
	}
}