package ezen;
public class Ex13
{
	public static void main(String[] args)
	{
		// 아래 코드를 참고해서 2단부터 9단까지 랜덤한 구구단을 출력하세요
		
		/*
		int target = (int)(Math.random() * 100%8)+2;		// Math.random()의 값은 실수(double)값으로 나오는데, 이걸 int로 강제 변환을 시키고
		int y = (int)(Math.random() * 100%8)+2;;			// 100을 곱하고 8로 나눈 나머지를 구하면 -> 0 ~ 7 -> 2 더해주면 2 ~ 9
		System.out.println(target + " x " + y + " = " + (target * y));
		*/
		
		// 원하는 숫자들: 2, 3, 4, 5, 6, 7, 8, 9 (8개)
		// (0+2), (1+2), (2+2), (3+2), (4+2), (5+2), (6+2), (7+2)
		// 0 ~ 7을 2씩 더하면 동일 범위의 숫자가 완성됨
		// 0 ~ 7 정수가 나오는 경우 -> 정수를 8로 나눈 나머지의 범위 -> 8로 나누면 0
		
		// 100을 8로 나눈 나머지에 2를 더한 숫자 10개를 랜덤하게 생성한 결과
		
		/*
		int count = 1;
		
		while (count <= 10)
		{
			int target = (int)(Math.random() * 100%8)+2;
			int y = (int)(Math.random() * 100%8)+2;;
			System.out.println(target + " x " + y + " = " + (target * y));
			count++;
		}
		*/
		
		
		int target = (int)(Math.random() * 1000%8)+2;
		int y = 1;
		while (y < 10)
		{
			System.out.println(target + " x " + y + " = " + (target * y));
			y++;
		}
	}
}