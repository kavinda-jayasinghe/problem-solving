package org.example.TwoSum;

import java.util.HashMap;

public class TwoSum {

    public static int[] method(int[] arr, int target) {

//[2,7,11]

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j = 0; j < arr.length; j++) {
            if(map.containsKey(arr[j]-target)) {
                return new int[]{map.get(target-arr[j]),j};
            }
            map.put(arr[j],j);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
}
