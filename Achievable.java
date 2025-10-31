/*
 * to find the achievable condition based on given condition.
 * Constraints: 1 <= num, t <= 50
 */
package com.Handsappln;
import java.util.*;

public class Achievable {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter num and t: ");
		int num=scan.nextInt();
		int t=scan.nextInt();
		int a=num+t+t;
		System.out.println("Achievable number: "+a);
		scan.close();
	}
}
