/*
 * To find the sum of the digits until answer in single digits.
 */
package com.Handsappln;
import java.util.*;

public class DigitsSum {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=scan.nextInt();
		while(n>10) {
			int sum=0,a;
			while(n>0) {
				a=n%10;
				sum+=a;
				n=n/10;
			}
			n=sum;
		}
		System.out.println(n);
	}
}
