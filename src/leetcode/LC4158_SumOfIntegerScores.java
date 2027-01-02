package leetcode;

import java.util.HashMap;
import java.util.Map;

public class LC4158_SumOfIntegerScores {

    static int getScore(int num) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        while (num > 0) {
            int digit = num % 10;
            freq.put(digit, freq.getOrDefault(digit, 0) + 1);
            num = num / 10;
        }
        int score = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > 1) {
                score += entry.getKey() * entry.getValue();
            }
        }
        return score;
    }

    public int scoresSum(int[] nums) {
        int score = 0;
        for (int num : nums) {
            score += getScore(num);
        }
        return score;
    }

    public static void main(String[] args) {
        LC4158_SumOfIntegerScores sol = new LC4158_SumOfIntegerScores();
        System.out.println("Test 1: " + sol.scoresSum(new int[]{121, 345, 777}) + " (Expected: 23)");
        System.out.println("Test 2: " + sol.scoresSum(new int[]{100, 2112}) + " (Expected: 6)");
    }
}
