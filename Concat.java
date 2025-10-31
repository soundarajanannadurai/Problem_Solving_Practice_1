/*
 * to perform array concatenation
 */
package com.Handsappln;
import java.util.*;

public class Concat {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size: ");
		int len=scan.nextInt(),i;
		int[] num=new int[len];
		int[] arr=new int[2*len];
		for(i=0;i<len;i++) {
			num[i]=scan.nextInt();
			arr[i]=num[i];
			arr[i+len]=num[i];
		}
		for(i=0;i<2*len;i++) {
			System.out.print(arr[i]+" ");
		}
		scan.close();
	}
}
