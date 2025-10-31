/*
 * to find the number of substring that start with 1 and end with 1.
 */
package com.Handsappln;
import java.util.*;

public class Substring {
	public static void main(String[] args) {
		System.out.print("Enter length of the string: ");
		Scanner scan=new Scanner(System.in);
		int l=scan.nextInt();
		System.out.print("Enter String: ");
		String str1=scan.next();
		char[] str=str1.toCharArray();
		int count=0,i,j,total=0;
		for(i=0;i<l;i++) {
			if(str[i]=='1') {
				count++;
			}
		}
		for(i=0;i<count;i++) {
			for(j=i;j<count-1;j++) {
				total++;
			}
		}
		System.out.println(total);
		scan.close();
	}
}
