/*
 * Find missing and repeating numbers.
 */
package com.Handsappln;
import java.util.*;

public class Missing {
	public static void main(String[] args) {
		System.out.print("Enter length: ");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt(),i,m=0,r=0;
		int[] arr=new int[n];
		System.out.println("Enter array:");
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		for(i=0;i<n;i++) {
			if(i+1!=arr[i]) {
				m=i+1;
			}
			else {
				r=i+1;
			}
		}
		System.out.println(r+" "+m);
		scan.close();
	}
}
