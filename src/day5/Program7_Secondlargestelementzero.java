package day5;

public class Program7_Secondlargestelementzero {
	static void secondlargest(int arr[])
	{
		int max=arr[0];
		for(int i=0;i<=arr.length-2;i++)
		{
			if (arr[i]> max)
				max=arr[i];
		}
		System.out.println(max=0);
	
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {100,200,300,400,500};
		secondlargest(arr);

	}

}
