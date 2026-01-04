package day5;

public class Program5_largestarrelement {
	static int largest(int arr[])
	{
		int max=arr[0];
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]>=max)
				max=arr[i];		
		}
		return max;	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {100,200,300,400,500,600};
		System.out.println(largest(arr));
	}

}
