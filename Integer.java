/*
 * to find the arrayu of given length such that the array sumis 0
 */
package com.Handsappln;
import java.util.*;
public class Integer {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size: ");
		int len=scan.nextInt(),i;
		int[] arr=new int[len];
		if(len==1) {
			arr[0]=0;
		}
		else if(len==2) {
			arr[0]=-1;
			arr[1]=1;
		}
		else {
			int l=-(len-2);
			for(i=0;i<len;i++,l++) {
				if((len%2==0) && l==0) {
					l++;
				}
				arr[i]=l;
				System.out.print(arr[i]+" ");
			}
		}
		scan.close();
	}
}
