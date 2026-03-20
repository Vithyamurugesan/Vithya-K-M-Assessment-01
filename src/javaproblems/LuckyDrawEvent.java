package javaproblems;

import java.util.Scanner;

public class LuckyDrawEvent {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("No of Participants:");
	        int n = sc.nextInt();

	        System.out.println("Token Numbers:");
	        int arr[] = new int[n];

	        for(int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        for(int i = 0; i < n; i++) {
	            int num = arr[i];     
	            int sum = 0;          
	            while(num > 0) {
	                int digit = num % 10;
	                sum += digit;
	                num = num / 10;
	            }

	            if(sum == 7) {
	                System.out.println("First Prize is to token: " + arr[i]);
	                
	            }
	            else if(sum == 5) {
	                System.out.println("Second Prize is to token: " + arr[i]);
	            }
	            else if(sum == 3) {
	                System.out.println("Third Prize is to token: " + arr[i]);
	            }
	        }

	        sc.close();
	    }
	}







