/*
 * To print the given word oin incremental pattern.
 */
package com.Handsappln;
import java.util.*;

public class Increment {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter String: ");
		String str1=scan.next();
		int len=str1.length(),i,j;
		char[] str=str1.toCharArray();
		for(i=0;i<len;i++) {
			for(j=0;j<=i;j++) {
				System.out.print(str[j]);
			}
			System.out.println();
		}
	}
}
