package org.example.LeetCode;

public class RemoveDuplicates {
    public void removeDuplicates(int[] arr) {
        int k=0;
        for(int i=0;i<arr.length;i++){
            arr[k]=arr[i];
            if(arr[k]!=arr[i+1]){
            arr[k+1]=arr[i+1];
            k++;
            }
        }
    }
}

//[1,1,2,3]


