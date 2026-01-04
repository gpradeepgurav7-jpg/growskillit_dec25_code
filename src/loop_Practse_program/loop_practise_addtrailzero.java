package loop_Practse_program;

public class loop_practise_addtrailzero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12;
		int result;
		int originalNum=num;
		int countdigit=0;
		while(num>0)
		{
			countdigit++;
			num=num/10;
		}
		if (countdigit==1)
		{
			result=originalNum*10;
		}
		else if(countdigit==2)
		{
			result=originalNum*100;
		}
		else
		{
			result=originalNum;
		}
		
		
		System.out.println(result);
	}

}
