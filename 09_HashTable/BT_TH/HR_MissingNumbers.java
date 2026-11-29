package BT_TH;

import java.util.*;

public class HR_MissingNumbers {
    // Cach 1: Hashmap thong thuong

    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        // Write your code here
        Map<Integer, Integer> map1 = new HashMap<>();

        for (int i : brr) {
            map1.put(i, map1.getOrDefault(i, 0) + 1);
        }
        for (int i : arr) {
            map1.put(i, map1.get(i) - 1);
        }

        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map1.entrySet()) {
            if (entry.getValue() != 0) {
                res.add(entry.getKey());
            }
        }

        Collections.sort(res);

        return res;
    }

    // Cach 2 sorting

    public static List<Integer> missingNumbers2(List<Integer> arr, List<Integer> brr) {
        Collections.sort(arr);
        Collections.sort(brr);
        int length = brr.size();
        int mLength = arr.size();
        List<Integer> res = new ArrayList<>();

        int j = 0;
        for (int i = 0; i < length; i++){
            if (j < mLength &&(int) arr.get(j) ==(int) brr.get(i)){
                j++;
            } else{
                if (res.size() == 0 ||(int) res.get(res.size() - 1) != (int) brr.get(i))
                    res.add(brr.get(i));
            }
        }
        Collections.sort(res);
        return res;
    }

    // 203 203 204 204 205 205 206 206 207 208
    // 203 203 204 204 204 205 205 205 206 206 206 207 208

    // Cach 3: Counting sort + Linear Probing
    public static List<Integer> missingNumbers3(List<Integer> arr, List<Integer> brr) {
        int[] count1 = new int[101];
        int[] count2 = new int[101];
        int minn = Collections.min(brr);

        for (int i = 0; i < brr.size(); i++) {
            count1[brr.get(i) - minn] += 1;
        }
        for (int i : arr) {
            count2[i - minn] += 1;
        }

        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < 101; i++) {
            if (count1[i] != count2[i]) {
                res.add(i + minn);
            }
        }
        Collections.sort(res);
        return res;
    }
}
/*
1. Hash table
    - Time complexity: O(n + m + k log k) ≈ O(n + m)
    - Space complexity: O(k)
2. Sorting
    - Time complexity: O(m log m)
    - Space complexity: O(1) phụ
3. Counting sort
    - Time complexity: O(n + m + R) ≈ O(n + m)
    - Space complexity: O(R)
 */