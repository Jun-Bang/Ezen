package ezen;
public class Ex05
{
	public static void main(String[] args)
	{
		// 논리 연산자 AND OR NOT
		// AND &&
		boolean result;
		result = true && true;
		System.out.println(result);		// true
		
		result = true && false;
		System.out.println(result);		// false
		
		result = false && true;
		System.out.println(result);		// false 앞이 false 니까 뒷부분 연산 안함
		
		result = false && false;
		System.out.println(result);		// false 앞이 false 니까 뒷부분 연산 안함
		
		// OR ||
		result = true || true;
		System.out.println(result);		// true 앞이 true 니까 뒷부분 연산 안함
		
		result = true || false;
		System.out.println(result);		// true 앞이 true 니까 뒷부분 연산 안함
		
		result = false || true;
		System.out.println(result);		// true
		
		result = false || false;
		System.out.println(result);		// false
		
		//결과를 boolean으로 반환하는 연산식
		boolean a,b;
		a = (1<2);		// true
		b = (1>2);		// false
		result = a && b;
		System.out.println(result);		// 둘중에 하나만 true여서 false로 출력
		result = a || b;
		System.out.println(result);		// 둘중에 하나라도 true여서 true로 출력
		// 부정 !
		System.out.println(!result);	// 바로 위에 값이 true인데 !result는 false로 출력
		
	}
}
