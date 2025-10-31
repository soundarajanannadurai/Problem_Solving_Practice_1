/*
 * to modify the given matrix depending on given condition.
 */
package com.Handsappln;
import java.util.*;

public class Matrix {
	public static void main(String[] args) {
		System.out.print("Enter rows and column: ");
		Scanner scan=new Scanner(System.in);
		int r=scan.nextInt();
		int c=scan.nextInt();
		int [][] arr=new int[r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=scan.nextInt();
			}
		}
		int c1=arr[0][0],c2=arr[0][1],c3=arr[0][2];
		for(int i=0;i<r;i++) {
			if(arr[i][0]>c1) {
				c1=arr[i][0];
			}
			if(arr[i][1]>c2) {
				c2=arr[i][1];
			}
			if(arr[i][2]>c2) {
				c3=arr[i][2];
			}
		}
		for(int i=0;i<r;i++) {
			if(arr[i][0]==-1) {
				arr[i][0]=c1;
			}
			if(arr[i][1]==-1) {
				arr[i][1]=c2;
			}
			if(arr[i][2]==-1) {
				arr[i][2]=c3;
			}
		}
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		scan.close();
	}
}
