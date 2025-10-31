/*
 * to find the maximum and minimum element in the array
 */
package com.Handsappln;
import java.util.*;
public class Minimum {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size: ");
		int len=scan.nextInt(),i,j,k=0;
        int[] arr=new int[len];
        for (i=0; i<len;i++) {
        	arr[i]=scan.nextInt();
        }
        int min=arr[0],max=arr[0];
        for(i=0;i<len;i++) {
        	for(j=i+1;j<len;j++) {
        		if(max<arr[j]) {
        			max=arr[j];
        		}
        		if(min>arr[j]) {
        			min=arr[j];
        		}
        	}
        }
        System.out.println("Minimum element: "+min);
        System.out.println("Maximum element: "+max);
        scan.close();
	}
}
