package basicjava;

import java.util.Scanner;

public class palendromeString {

	public static void main(String[] args) {
		System.out.println("enter the String");
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		int i =0;
		int j = s.length()-1;
		int flag=0;
		
		while(i<j&&flag==0)
		{
			if(s.charAt(i)!=s.charAt(j))
			{
				flag=1;
				i++;j--;
				System.out.println("not matched");
			}
			
		}
		
		
		

	}

}
