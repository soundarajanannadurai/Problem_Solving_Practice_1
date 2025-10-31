/*
 * to find how many usable pens we can buy
 */
package com.SelfPracticeappln;
import java.util.*;
public class UsablePens {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int t=scan.nextInt();
		while(t-->0) {
			int n,r,k,c;
			n=scan.nextInt();
			r=scan.nextInt();
			k=scan.nextInt();
			c=scan.nextInt();
			int max=0;
			for(int i=0;i<n;i++) {
				int recycle=i;
				int money=r+(recycle*k);
				int refil=money/c;
				int use=Math.min(n-recycle, refil);
				max=Math.max(max, use);
			}
			System.out.println(max);
		}
		scan.close();

	}

}
