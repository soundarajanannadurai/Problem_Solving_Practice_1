/*
 * To find the pivot element.
 * No negative numbers
 * value upto 1000
 */
package com.Handsappln;
import java.util.*;

public class Pivot {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=scan.nextInt();
		int total= (n*(n+1))/2;
		int left=0,right;
		int a=1;
		for(int i=1;i<=n;i++) {
			left+=i;
			right=total-left+i;
			if(left == right) {
				a=0;
				System.out.println(i);
			}
		}
		if(a==1) {
			System.out.println("-1");
		}
		scan.close();
	}
}
