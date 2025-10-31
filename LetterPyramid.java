/*
 * to print the pyramid of letters in reverse order
 */
package com.SelfPracticeappln;
import java.util.*;

public class LetterPyramid {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int i,j;
		for(i=0;i<n;i++) {
			for(j=0;j<n-i-1;j++) {
				System.out.print(" ");
			}
			for(char c=(char)('A'+i);c>='A';c--) {
				System.out.print(c);
			}
			System.out.println();
		}
	}
}
