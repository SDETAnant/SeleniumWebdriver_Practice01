package javaPractice;

import java.util.TreeSet;

public class Stringprog {
	
	public static void main(String[] args) {

		   String[] arr = {"ram", "sam", "nik"};
		    for (String str : arr) {
	            String rev = "";
	            for (int i = str.length() - 1; i >= 0; i--) {
	                rev = rev + str.charAt(i);
	            }

	            System.out.print(rev+ " ");
	        }

		// TODO Auto-generated method stub
	/*	double arr[]={2,9,9.5,2,3,4,5,7,8,10,10,10,10};

		int n=2;

		TreeSet<Double> set=new TreeSet<>();
		
		for(double num : arr)
		{
			set.add(num);
		}
		
		if(n > set.size())
		{
			System.out.println("Invalid value of n");
			return;
		}
		for(int i=1;i<n;i++)
		{
		set.pollLast();
	   }
  System.out.println(n +"th largest number : "+set.last());*/
}}
