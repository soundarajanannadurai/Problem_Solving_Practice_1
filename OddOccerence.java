/*
 * to find the odd number of occured elements in the array
 */
package com.SelfPracticeappln;
import java.util.*;

public class OddOccerence {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		int i,j;
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		for(i=0;i<n;i++) {
			int count=0;
			for(j=0;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count%2!=0) {
				System.out.println(arr[i]);
				return;
			}
		}
		scan.close();
	}

}
