package day4;

public class Program6_Loacalglobal {
	static int num3=10; //Global Variable
	static void methodA(int num1)//Local Variable
	{
		System.out.println(num1 + num3);
	}
	static void methodB(int num2)
	{
		System.out.println(num2+num3);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  int num1=25;
		  int num2=34;
		  System.out.println(num1 +num3);
		  System.out.println(num2 + num3);

	}

}
