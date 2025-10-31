/*
 * to find the leader element (greater than all the elements to the right.
 */
package com.Handsappln;
import java.util.*;

public class Leader {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size: ");
		int len=scan.nextInt(),i,j;
        int[] arr=new int[len];
        for (i=0; i<len;i++) {
        	arr[i]=scan.nextInt();
        }
        for(i=0;i<len;i++) {
        	int max=arr[i],k=0;
        	for(j=i+1;j<len;j++) {
        		if(max<arr[j]) {
        			k=1;
        			break;
        		}
        	}
        	if(k==0) {
        		System.out.print(max+" ");
        	}
        }
        scan.close();
	}
}
