package javaproblems;

import java.util.Scanner;

public class SecureAssureLimit {
	    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int input1=sc.nextInt();
            int input2=sc.nextInt();
            int input3=sc.nextInt();

	        int h1 = input1 / 100;
	        int t1 = (input1 / 10) % 10;
	        int u1 = input1 % 10;

	        int h2 = input2 / 100;
	        int t2 = (input2 / 10) % 10;
	        int u2 = input2 % 10;

	        int h3 = input3 / 100;
	        int t3 = (input3 / 10) % 10;
	        int u3 = input3 % 10;

	        int hundreds = Math.min(h1, Math.min(h2, h3));
	        int tens = Math.min(t1, Math.min(t2, t3));
	        int units = Math.min(u1, Math.min(u2, u3));
 
	        int maxDigit = Math.max(
	                Math.max(Math.max(h1, t1), u1),
	                Math.max(Math.max(Math.max(h2, t2), u2),
	                         Math.max(Math.max(h3, t3), u3))
	        );

	        int pin = maxDigit * 1000 + hundreds * 100 + tens * 10 + units;

	        System.out.println("PIN = " + pin);
	    }
}
