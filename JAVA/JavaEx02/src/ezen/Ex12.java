package ezen;
public class Ex12
{
	public static void main(String[] args)
	{
		// Math.random()
		// 0이상 1 미만의 실수를 생성
		double d = Math.random();
		System.out.println(d);
		// 6면체 주사위 : 1, 2, 3, 4, 5, 6
		
		// 0 ~ 1.123 10 미만
		// 1의 자리수에 올 수 있는 숫자 -> 0~ 9
		
		// d를 10으로 나눈 나머지 -> 0~ 9
		// (0 ~ 9) + 1 => 1 ~ 10
		
		// 정수를 6으로 나눈 나머지의 범위
		// 0 ~ 5
		// (0 ~ 5) + 1
		// 1 ~ 6
		
		int result = (int)((d * 10) % 6)+1;
		// double 값 d를 10으로 곱하면 -> 0.21235 -> 2.1235 한자리 올리고 -> 6으로 나눈 나머지 -> 2
		System.out.println(result);
		System.out.println("----------");
		
		int count = 0;
		while (count < 6)
		{
			d = Math.random();
			result = (int)((d * 100) % 45)+1;		// 1~ 45까지
			System.out.println(result);
			count++;
		}
		
	}
}