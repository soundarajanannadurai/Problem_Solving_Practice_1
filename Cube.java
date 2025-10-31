/*
 * in how many ways express the given number into sum of cubes of two number.
 * the first number range from 1 and second number from 0.
 */

package com.Handsappln;
import java.util.*;
public class Cube {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=scan.nextInt();
		int count=0;
		for(int i=1;i<=n;i++) {
			for(int j=0;j<=n;j++) {
				if(i*i*i+j*j*j==n) {
					count++;
				}
				if(i*i*i+j*j*j>n) {
					break;
				}
			}
		}
		if(count>0) {
			System.out.println(count);
		}
		else {
			System.out.print("Not possible");
		}
	}
}
