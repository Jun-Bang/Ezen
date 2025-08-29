package ezen;
public class Ex02
{
	public static void main(String[] args)
	{
		// 반복문의 제어
		// break; 반복을 종료
		for(int i = 0; i < 100; i++)
		{
			if(i==10)
			{
				// 반복문 내에서 break; 를 실행하게 되면
				// 반복문을 종료합니다
				break;
			}
			else
			{
				System.out.println(i);
			}
		}
		
		// continue; 다음 반복으로 진행
		// 1 ~ 100까지 100번 반복, 홀수만 출력
		for(int i = 1; i <= 100; i++)
		{
			if(i % 2 == 0)
			{
				// 반복문 내에서 continue; 를 실행하면 이후에 코드를 실행하지 않고, 다음 반복으로 진행
				continue;
			}
			else
			{
				System.out.println("i : " +i);
			}
		}
		
		int myDice = 0;
		int comDice = 0;
		while(true)
		{
			myDice = (int)(Math.random()*10%6)+1;
			comDice = (int)(Math.random()*10%6)+1;
			System.out.println("내 주사위 : " + myDice);
			System.out.println("컴 주사위 : " + comDice);
			if(myDice > comDice)
			{
				System.out.println("승리");
				break;
				// 내가 이겨야 끝남
			}
			else if(myDice < comDice)
			{
				System.out.println("패배");
				continue;
				// 내가 패배하면 다시
				// continue; 없으면, 패배 후 무승부가 같이 찍힘
			}
			else
			{
				System.out.println("무승부");
				// continue; 없어도 돌아가는데, else if에서 continue가 없으면, else까지 내려옴.
			}
		}
		System.out.println("------------");
		
		
		
		while(true)
		{
			myDice = (int)(Math.random()*10%6)+1;
			myDice += (int)(Math.random()*10%6)+1;
			
			comDice = (int)(Math.random()*10%6)+1;
			comDice += (int)(Math.random()*10%6)+1;
			// 주사위를 두번 돌려서 합친 값으로 비교
			
			System.out.println(myDice+ " vs "+ comDice);
			if(myDice > comDice)
			{
				System.out.println("승리");
				break;
			}
			else if(myDice < comDice)
			{
				System.out.println("패배");
				continue;
			}
			System.out.println("무승부");
		}
	}
}