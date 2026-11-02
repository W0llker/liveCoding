package LeetCode;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TBankTwo {
    static void main() {
        System.out.println(TBankTwo.chekString(7));
    }

    public static String chekString(int n) {
        Map<String, Integer> map = new HashMap<>();
        String result = "";
        int maxCount = 0;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == maxCount) {
                result += " " + entry.getKey();
            }
        }
        return result;
    }
}
