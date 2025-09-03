package org.example.LeetCode;


import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void removeZero(int[] nums) {
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                arr.add(nums[i]);
            }
        }
        for(int d:arr){
            System.out.print(d+" ");
        }
    }

    public static void main(String[] args) {
        int[] nums={1, 0, 3, 0, 5, 4, 0, 9, 0, 6};
        removeZero(nums);
    }
}