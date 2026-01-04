package day4;

public class Program5_methods {
	static boolean checkEven(int num)
	{
		if (num%2==0)
			return true;
		else
			return false;
	}
	static void incByFive(int num)
	{
		int ans=num+5;
		System.out.println(ans);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean result1=checkEven(23);
		boolean result2=checkEven(46);
		System.out.println(result1);
		System.out.println(result2);
		incByFive(25);

	}

}
