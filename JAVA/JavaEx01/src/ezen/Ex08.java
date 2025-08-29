package ezen;
public class Ex08
{
	public static void main(String[] args)
	{
		// 부호/증감 연산자
		// 숫자에 부호로 + - :
		// 5 -> +5 / -5
		// -5 -> +-5 / --5
		
		int a = +10;
		int b = -10;
		a = +a;
		b = -b;
		System.out.println(a);		// +10에 +부호만 추가 -> +(+10) => 10
		System.out.println(b);		// -10에 -부호만 추가 -> -(-10) => 10
		System.out.println("---------------");
		
		// 증감 연산자
		// 5++ : 5를 1증가 해주세요
		// 5-- : 5를 1감소 해주세요
		// a++;		// a 변수의 값(10) 호출 한 후, 1 증가 -> 11 -> 후에 출력
		// b--;		// b 변수의 값(-10) 호출 한 후, 1 감소 -> 9 -> 후에 출력
		
		++a;		// a 변수 값 호출 전, 1 증가
		--b;		// b 변수 값 호출 전, 1 감소
		System.out.println(a);
		System.out.println(b);
		System.out.println("---------------");

		a = a + 10;			// 원래 이렇게 하던걸
		System.out.println(a);
		b = b - 10;
		System.out.println(b);
		a += 10;			// 이렇게 줄여버림
		System.out.println(a);
		b -= 10;
		System.out.println(b);

		a += 1;
		b -= 1;
		a++;
		b--;
		
		a = 10;
		b = 5;
		System.out.println(a++);		// a 값을 프린트 한 후에, 1 증가
		System.out.println(a);			// 그 이후에 프린트하면, 1이 증가된 값(11)을 보여줌
		System.out.println(b--);		// b 값을 프린트 한 후에, 1 감소
		System.out.println(b);			// 그 이후에 프린트하면, 1이 감소된 값(4)를 보여줌
		System.out.println("---------------");
		
		a = 10;
		b = 5;
		System.out.println(++a);		// a 값에 먼저 1을 증가 한 후에, a 값 프린트
		System.out.println(a);			// 위와 동일한 값 출력
		System.out.println(--b);		// b 값에 먼저 1을 감소 한 후에, b 값 프린트
		System.out.println(b);			// 위와 동일한 값 출력
		System.out.println("---------------");
		
		a = 10;
		b = 5;
		System.out.println(a++ + 10);	// a 값에(10) 10을 더한 값을 프린트 한 후(10+10=20), a 값에(10) 1 증가(11)
		System.out.println(a);			// 위에서 a 값에 1을 더한 값이 출력됨 (11)
		System.out.println(b-- - 10);	// b 값에(5) -10을 뺀 값을 프린트 한 후 (5-10=-5), b 값에(5) 1 감소(4) 
		System.out.println(b);			// 위에서 b 값에 1을 뺀 값이 출력됨 (4)
		System.out.println("---------------");
		
		a = 10;
		b = 5;
		System.out.println(++a + 10);	// a 값에(10) 1을 먼저 더하고, 10을 더한 후 프린트 (10+1+10=21)
		System.out.println(a);			// 위에서 a 값에 1을 더한 값이 출력됨 (11)
		System.out.println(--b - 10);	// b 값에(5) 1을 먼저 빼고, 10을 뺀 후 프린트 (5-1-10=-6)
		System.out.println(b);			// 위에서 b 값에 1을 뺀 값이 출력됨 (4)
		System.out.println("---------------");
	}
}