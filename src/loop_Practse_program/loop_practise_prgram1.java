package loop_Practse_program;

public class loop_practise_prgram1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=7685;
		//output=7080
		//7000 +80
		//[index4]*1000 + [index 2*10]
		int newNum=0;
		int count=0;
		while(num>0)
		{
			count++;
			int lastdigit=num%10;
			if(count==2)
				newNum=lastdigit*10+newNum;
			else if(count==4)
				newNum=lastdigit*1000+newNum;
			num=num/10;
		}
		System.out.println(newNum);

	}

}
