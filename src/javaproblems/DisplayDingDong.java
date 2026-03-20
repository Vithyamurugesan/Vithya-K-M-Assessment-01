package javaproblems;

import java.util.Scanner;

public class DisplayDingDong {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			if(i%5==0 && !(i%10==0)) {
				System.out.print("Ding ");
			}
			else if(i%10==0) {
				System.out.print("Dong ");
			}
			else {
				System.out.print(i+" ");
			}
		}
		sc.close();
	}
}
