/*
 * to find whether the given sentence is palindrome or not
 */
package com.SelfPracticeappln;
import java.util.*;

public class Palindrome {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		s=s.toLowerCase();
		int l=s.length();
		char[] str=s.toCharArray();
		StringBuilder c=new StringBuilder();
		for(int i=0;i<l;i++) {
			if(str[i]>='a' && str[i]<='z') {
				c.append(str[i]);
			}
		}
		String s1=c.toString();
		String s2=c.reverse().toString();
		if(s1.equals(s2)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	}

}
