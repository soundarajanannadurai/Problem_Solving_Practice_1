package com.SelfPracticeappln;
import java.util.*;

public class CopyBits {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int x=scan.nextInt();
		int y=scan.nextInt();
		int l=scan.nextInt();
		int r=scan.nextInt();
		for(int i=l;i<=r;i++) {
			int bit=1<<(i-1);
			if((y & bit)!=0) {
				x |=bit;
			}
		}
		System.out.println(x);
		scan.close();
	}
}
