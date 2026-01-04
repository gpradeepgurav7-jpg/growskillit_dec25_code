package day4;

public class Program7_PassbyValue {
	static int incByFive(int num2)
	{
		int ans=num2+5;
		return ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num2=10;
		int result=incByFive(num2);
		System.out.println(result);
		System.out.println(num2);
		
		

	}

}
