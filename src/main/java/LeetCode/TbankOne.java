package LeetCode;

import java.util.*;

public class TbankOne {
    static void main() {
        System.out.println(TbankOne.multitude(4, new int[]{1, 2, 1, 2}));
    }

    public static String multitude(int n, int[] mass) {
        Arrays.sort(mass);
        int max = Arrays.stream(mass).max().getAsInt();
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0, j = 1; i < n; i++) {
            if (!map.containsKey(j)) {
                List<Integer> list = new ArrayList<>();
                list.add(mass[i]);
                map.put(j, list);
                if (mass[i] == max)
                    j++;
            } else {
                int sum = 0;
                List<Integer> list = map.get(j);
                for (Integer integer : list) {
                    sum += integer + mass[i];
                    if (sum == max) {
                        j++;
                    } else if (sum > max) {
                        return "NO";
                    }
                }
                list.add(mass[i]);
            }
        }
        for (int key : map.keySet()) {
            System.out.println(map.get(key));
        }
        return "Yes";
    }
}

