/*
 * You own a Goal Parser that can interpret a string command from given condition.
 */
package com.Handsappln;
import java.util.*;

public class Goal {
	public static void main(String[] args) {
		System.out.print("Enter String: ");
		Scanner scan=new Scanner(System.in);
		String str=scan.next();
		str=str.replace("()","o");
		str=str.replace("(al)","al");
		System.out.println(str);
		scan.close();
	}
}
