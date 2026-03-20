package javaproblems;

import java.util.Scanner;

public class PerfectNumber {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a positive integer: ");
	        int num = sc.nextInt();

	        int sum = 0;

	        for(int i = 1; i <= num / 2; i++) {
	            if(num % i == 0) {
	                sum += i;
	            }
	        }

	        if(sum == num) {
	            System.out.println("The given number is perfect");
	        } else {
	            System.out.println("The given number is not perfect");
	        }

	        sc.close();
	    }
	}

