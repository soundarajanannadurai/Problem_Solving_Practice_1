/*
 * to move the zero to the end of the array.
 */
package com.SelfPracticeappln;
import java.util.*;

public class MoveZero {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int t=scan.nextInt();
		while(t-->0) {
			int n=scan.nextInt();
			int[] arr=new int[n];
			int[] a=new int[n];
			int i,j=0;;
			for(i=0;i<n;i++) {
				arr[i]=scan.nextInt();
				if(arr[i]!=0) {
					a[j++]=arr[i];
				}
			}
			for(i=0;i<n;i++) {
				System.out.print(a[i]+" ");
			}
		}
		scan.close();
	}
}
