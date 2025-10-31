/*
 * to find the alternate sum of the digits
 */
package com.SelfPracticeappln;
import java.util.*;

public class AlternateSum {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int sum=0;
		int s=1;
		while(n>0) {
			int a=n%10;
			sum+=a*s;
			s=s*-1;
			n/=10;
		}
		System.out.println(sum);
		scan.close();
	}
}
