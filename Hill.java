/*
 * To find the hills and valley based on given condition.
 */
package com.Handsappln;
import java.util.*;

public class Hill {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int len=scan.nextInt();
        int[] nums=new int[len];
        for (int i=0; i<len;i++) {
        	nums[i]=scan.nextInt();
        }
        int count=0;
        for(int i=1;i<len-1;i++) {
            if(nums[i]==nums[i-1]) {
            	continue;
            }
            int left=i-1;
            while(left>=0&&nums[left]==nums[i]) {
            	left--; 
            }
            int right=i+1;
            while(right<len&&nums[right]==nums[i]) {
            	right++; 
            }
            if(left>=0&&right<len) {
                if((nums[i]>nums[left] && nums[i] > nums[right])
                		||(nums[i]<nums[left] && nums[i]<nums[right])) {
                    count++;
                }
            }
        }
        System.out.println(count);
        scan.close();
    }
}
