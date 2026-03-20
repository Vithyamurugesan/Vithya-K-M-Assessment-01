package javaproblems;

import java.util.Scanner;


public class MarkAnalysis {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the scoress (enter a negative number to stop input):");
		int arr[]=new int[50];
		for(int i=0;i<50;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]<0) {
				break;
			}
		}
		
	}
}


