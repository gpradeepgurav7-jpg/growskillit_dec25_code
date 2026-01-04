package loop_Practse_program;

public class loop_practise_fibonessi {
	static  int printFibonacci(int n)
	{
		int i=0;
		int firstnum=0;
		int secondum=1;
		int nextnum;
		while(i<n)
		{
			System.out.println(firstnum + " ");
			nextnum=firstnum + secondum;
			firstnum=secondum;
			secondum=nextnum;
			i++;
		}
		return n;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			int n=10;
			System.out.println(printFibonacci(n));
		
		

}
	
}

