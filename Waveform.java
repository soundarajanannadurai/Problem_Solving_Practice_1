package com.Handsappln;
import java.util.*;
public class Waveform {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size: ");
		int len=scan.nextInt(),i,j,k=0;
        int[] arr=new int[len];
        for (i=0; i<len;i++) {
        	arr[i]=scan.nextInt();
        }
        Arrays.sort(arr);
        for(i=0;i<len/2;i++) {
        	System.out.print(arr[i]+" ");
        	System.out.print(arr[len-1-i]+" ");
        }
        if(len%2!=0) {
        	System.out.print(len/2);
        }
        scan.close();
	}

}
