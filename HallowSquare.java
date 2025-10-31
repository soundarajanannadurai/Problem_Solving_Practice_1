/*
 * to print the hallow square pattern
 */
package com.SelfPracticeappln;
import java.util.*;

public class HallowSquare {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int i,j;
		for(i=1;i<=n;i++) {
			for(j=1;j<=n;j++) {
				if(i==1 ||i==n ||j==1 || j==n) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		scan.close();
	}
}
