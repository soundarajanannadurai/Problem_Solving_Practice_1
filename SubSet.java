/*
 * to find the minimum subset of the sting contains 0,1,2
 */
package com.SelfPracticeappln;
import java.util.*;

public class SubSet {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		int n=s.length();
		int len=Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			Set<Character> set=new HashSet<>();
			for(int j=i;j<n;j++) {
				set.add(s.charAt(j));
				if(set.contains('0')&&set.contains('1')&&set.contains('2')) {
					len=Math.min(len, j-i+1);
					break;
				}
			}
		}
		if(len==Integer.MAX_VALUE) {
			System.out.println(-1);
		}
		else {
			System.out.println(len);
		}
		scan.close();
	}
}
