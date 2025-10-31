/*
 * to print the square pattern with continuous letter
 */
package com.SelfPracticeappln;
import java.util.*;

public class SquarePattern {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int i,j;
		char c='A';
		for(i=0;i<n;i++) {
			for(j=0;j<n;j++) {
				System.out.print(c);
				c++;
			}
			System.out.println();
		}
	}
}
