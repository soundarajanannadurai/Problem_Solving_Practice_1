/*
 * to find the delay time of the train
 */
package com.SelfPracticeappln;
import java.util.*;

public class Delay {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int d=scan.nextInt();
		int t=a+d;
		if(t>=24) {
			System.out.println(t-24);
		}
		else {
			System.out.println(t);
		}
		scan.close();
	}
}
