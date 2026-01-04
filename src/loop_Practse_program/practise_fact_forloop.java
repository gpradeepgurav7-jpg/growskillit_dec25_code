package loop_Practse_program;

public class practise_fact_forloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int sum=0;
		int num=4598;
		
		while (num!=0)
		{
			int lastdigit=num%10;
			sum=sum+lastdigit;
			num=num/10;
			
			
		}
		System.out.println(sum);
	}
}
