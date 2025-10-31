/*
 * to print the hallow left triangle pattern.
 */
package com.Handsappln;
import java.util.*;

public class Pattern {
	public static void main(String[] args) {
		System.out.print("Enter the rows: ");
		Scanner scan=new Scanner(System.in);
		int row=scan.nextInt(),i,j,k;
		for(i=0;i<row-1;i++) {
			for(j=0;j<=i;j++) {
				if(j==0 || j==i) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		for(i=0;i<row;i++) {
			System.out.print("* ");
		}
	}
}
