package ezen;
public class Ex08{
	public static void main(String[] args) 
	{
		// 1부터 10까지 while문으로 출력해주세요
		int count = 0;	// 작업 회수를 기록하는 변수 -> 0, 1, 2, ... , 9 => 10번
		int number = 1;
		while (count < 10)
		{
			System.out.println("count : " + count);
			System.out.println("number : " + number);
			count++;
			number++;
		}
		System.out.println("----------");
		// while문의 중첩
		// A-1, A-2, A-3, ... , A-7, A-8, A-9 => 9번 작업
		count = 0;
		while (count < 9)
		{
			System.out.println("A-"+(count+1));
			count++;
		}
		
		System.out.println("----------");
		
		count = 1;
		while (count <= 9)
		{
			number = 1;
			while(number <= 9)
			{
				System.out.println(count + "-" + number);
				number++;
			}
			count++;
			System.out.println("----------");
		}
		
		
		count = 2;
		while (count <= 9)
		{
			number = 1;
			while(number <= 9)
			{
				System.out.print(count + " * " + number + " = ");
				System.out.println(count * number);
				number++;
			}
			count++;
			System.out.println("----------");
		}
	}
}