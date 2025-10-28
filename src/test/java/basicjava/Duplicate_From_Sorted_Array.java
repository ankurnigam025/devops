package basicjava;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Duplicate_From_Sorted_Array {

	public static void main(String[] args) 
	{
       int a[]= {1,1,2,9,3,4,4,4,5,5,5,6,6,6};
       
      //HashSet<Integer> hs = new HashSet<Integer>();
       
       LinkedHashSet <Integer> hs = new LinkedHashSet<Integer>();
      
      for(int i=0;i<a.length;i++)
      {
    	  hs.add(a[i]);
      }
      
      for(int no:hs)
      {
    	  System.out.println(no+" ");
      }

	}

}
