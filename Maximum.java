/*
 * to find the most occurrence char in the string.
 */
package com.Handsappln;
import java.util.*;
import java.util.ArrayList;

public class Maximum {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the string: ");
		String s=scan.next();
		int l=s.length();
		char[] str=s.toCharArray();
		int[] arr=new int[26];
		for(int i=0;i<l;i++) {
			char ch=str[i];
			arr[ch-97]++;
		}
		char max='z';
		int maximum=0;
		for(int i=0;i<26;i++) {
			if(arr[i]>maximum) {
				maximum=arr[i];
				max=(char)(i+97);
			}
		}
		System.out.println(max);
		scan.close();
	}
}
