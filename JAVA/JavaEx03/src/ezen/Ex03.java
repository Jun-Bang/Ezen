package ezen;
public class Ex03
{
	public static void main(String[] args)
	{
		// for문의 중첩
		
		for(int i = 1; i < 10; i++)
		{
			System.out.println(i);
		}
		for(int j = 1; j < 10; j++)
		{
			System.out.println(j);
		}
		System.out.println("-----------");
		
		
		for(int i = 1; i < 10; i++)
		{
			System.out.println("i : " + i);
			for(int j = 1; j < 10; j++)
			{
				System.out.println("j : " + j);
			}
		}
		
		
		for(int firstDigit = 2; firstDigit < 10; firstDigit++)
		{
			for(int secondDigit = 1; secondDigit < 10; secondDigit++)
			{
				System.out.println(firstDigit + " × " + secondDigit + " = " + firstDigit * secondDigit);
			}
			System.out.println("----------");
		}
		
	}
}