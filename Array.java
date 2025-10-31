/*
 * To find the two array are equal or not.
 * 1  <= word1.length, word2.length <= 10^3
 * 1 <= word1[i].length, word2[i].length <= 10^3

 */
package com.Handsappln;
import java.util.*;

public class Array {
	public static void main(String[] args) {
		System.out.print("Enter 1st and 2nd array length: ");
		Scanner scan=new Scanner(System.in);
		int l1=scan.nextInt(),i;
		int l2=scan.nextInt();
		
		String[] word1=new String[l1];
		String[] word2=new String[l2];
		System.out.println("Enter first array:");
		for(i=0;i<l1;i++) {
			word1[i]=scan.next();
		}
		System.out.println("Enter second array:");
		for(i=0;i<l2;i++) {
			word2[i]=scan.next();
		}
		String str1=word1[0],str2=word2[0];
		for(i=1;i<l1;i++) {
			str1=str1.concat(word1[i]);
		}
		for(i=1;i<l2;i++) {
			str2=str2.concat(word2[i]);
		}
		if(str1.equals(str2)) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
}
