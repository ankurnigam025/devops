package basicjava;

import java.util.Scanner;

public class PalendromeNumber_ulta_Seedha_Barabar {

	public static void main(String[] args) {
		System.out.println("enter the number");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int reverse_num=0;
		int temp = num;
		
		while(temp>0)
		{
			int reminder = temp%10;
			
			reverse_num = reverse_num*10 + reminder;
			
			temp = temp/10;
			
			
		}
		
		if(num ==reverse_num)
		{
			System.out.println("matched");
		}
		else
		{
			System.out.println("not matched");
		}

	}

}
