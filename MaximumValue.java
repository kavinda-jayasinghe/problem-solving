package org.example;

import java.util.*;

public class MaximumValue {
    public void maxVal(int [] arr) {

        int secmaxVal=0;
        int maxVal=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>maxVal){
                 secmaxVal=maxVal;
                maxVal=arr[i];
            }
        }
        System.out.println("max val "+maxVal+secmaxVal);
    }

    public String duplicate(int[] arr) {
        Set<Integer> set=new HashSet<>();
        List<Integer> set1=new ArrayList<>();



        for (int i=0;i<arr.length;i++){

            if (set1.contains(arr[i]))
            {
                return "duplicate ";
            }else {
                set1.add(arr[i]);

            }
        }
        return "no";



    }
}
