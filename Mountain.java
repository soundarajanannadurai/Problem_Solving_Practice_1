/*
 * to find the peak elements that satisfy the given condition
 */
package com.Handsappln;
import java.util.*;

public class Mountain {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size: ");
		int len=scan.nextInt(),i,j,k=0;
        int[] arr=new int[len];
        for (i=0; i<len;i++) {
        	arr[i]=scan.nextInt();
        }
        if(len<3) {
        	System.out.println("false");
        	k=1;
        	return;
        }
        int large=0;
        for(i=1;i<len;i++) {
        	if(arr[i]>arr[i-1]) {
        		large=1;
        	}
        	else {
        		break;
        	}
        }
        if(large==0 || large==len-1) {
        	System.out.println("false");
        	k=1;
        	return;
        }
        for(i=large+1;i<len;i++) {
        	if(arr[i]>=arr[i-1]) {
        		System.out.println("false");
            	k=1;
            	return;
        	}
        }
        if(k==0) {
        	System.out.println("true");
        }
        scan.close();
	}
}
