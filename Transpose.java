/*
 * to print the transpose of the matrix.
 */
package com.SelfPracticeappln;
import java.util.*;

public class Transpose {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int r,c,i,j;
		r=scan.nextInt();
		c=scan.nextInt();
		int[][] mat=new int[r][c];
		int tr[][] =new int[c][r];
		for(i=0;i<r;i++) {
			for(j=0;j<c;j++) {
				mat[i][j]=scan.nextInt();
				tr[j][i]=mat[i][j];
			}
		}
		for(i=0;i<c;i++) {
			for(j=0;j<r;j++) {
				System.out.print(tr[i][j]+" ");
			}
			System.out.println();
		}
	}
}
