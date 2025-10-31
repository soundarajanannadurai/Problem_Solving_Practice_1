/*
 * find humming distance between two integers.
 */
package com.Handsappln;
import java.util.*;

public class Hamming {
	public static void main(String[] args) {
		System.out.print("Enter x and y: ");
		Scanner scan=new Scanner(System.in);
		int x=scan.nextInt();
		int y=scan.nextInt(),a=0,b=0,c=0,count=0;
		while(x>0 || y>0){
			a=x&1;
			b=y&1;
			c=a^b;
			if(c==1) {
				count++;
			}
			x=x>>1;
			y=y>>1;
		}
		System.out.println(count);
		scan.close();
	}
}
