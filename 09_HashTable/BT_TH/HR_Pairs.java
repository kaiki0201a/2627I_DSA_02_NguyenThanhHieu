package BT_TH;

// a - b = k -> a - k = b

import java.util.*;

public class HR_Pairs {
    public static int pairs(int k, List<Integer> arr) {
        // Write your code here
        Collections.sort(arr);
        Map<Integer, Boolean> map = new HashMap<>();
        int res = 0;

        for (int i: arr){
            if (map.containsKey(i -k)){
                res++;
            }
            map.put(i, true);
        }
        return res;
    }
}
