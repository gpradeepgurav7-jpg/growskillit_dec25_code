package day5;

public class Program4_sumofarray {
	static int sum(int arr[])
	{
		int total=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			total=total + arr[i];
		}
		return total;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5};
		int result=sum(arr);
		System.out.println(result);

	}

}
