/*
 * to print a specific pyramidpattern 
 * where each row contains a number 
 * surrounded by asterisks (*). 
 */
package com.Handsappln;
import java.util.*;

public class Pattern1 {
	public static void main(String[] args) {
		System.out.print("Enter the rows: ");
		Scanner scan=new Scanner(System.in);
		int row=scan.nextInt(),i,k;
		for(i=0;i<row;i++) {
			for(k=1;k<=i;k++) {
				System.out.print("*");
			}
			System.out.print(i+1);
			for(k=1;k<=i;k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		scan.close();
	}
}
