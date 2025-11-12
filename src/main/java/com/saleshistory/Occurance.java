package com.saleshistory;

public class Occurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Priyanka";
		int[] charCount=new int[256];


		for(int i=0;i<str.length();i++){
		   char c= str.charAt(i);
		   charCount[c]++;

		}


		for(int i=0;i<charCount.length;i++){
		  if(charCount[i]>1){
		  System.out.println(charCount);
		     
		}

		}

	}

}
