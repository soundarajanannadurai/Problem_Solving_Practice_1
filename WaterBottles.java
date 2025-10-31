/*
 * to find the number of bottles drunk based on given constraints
 */
package com.SelfPracticeappln;
import java.util.*;;

public class WaterBottles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int b=scan.nextInt();
		int e=scan.nextInt();
		int sum=b;
		int empty=b;
		while(empty>=e) {
			int full=(empty/e);
			sum+=full;
			empty=full+(empty%e);
		}
		System.out.println(sum);
		scan.close();
	}

}
