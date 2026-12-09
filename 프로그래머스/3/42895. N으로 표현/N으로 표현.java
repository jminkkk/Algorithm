import java.util.*;

class Solution {
    public int solution(int N, int number) {
        if (N == number) return 1;
        
        List<Set<Integer>> dp = new ArrayList<>();
        for (int i = 0; i <= 8; i++) {
            Set<Integer> nums = new HashSet<>();
            dp.add(nums);
            
            if (i == 0) continue;

            String strN = String.valueOf(N);
            int nRepeatNum = Integer.parseInt(strN.repeat(i));
            nums.add(nRepeatNum);
        }

        for (int i = 1; i <= 8; i++) {
            Set<Integer> now = dp.get(i);
            
            for (int j = 1; j < i; j++) { // 2
                Set<Integer> left = dp.get(j);
                Set<Integer> right = dp.get(i - j);

                for (int leftN: left) {
                    for (int rightN: right) {
                        now.add(leftN + rightN);
                        if (leftN - rightN > 0) now.add(leftN - rightN);
                        now.add(leftN * rightN);
                        if (leftN - rightN >= 0 && rightN != 0) now.add(leftN / rightN);
                    }
                }
            }

            if (now.contains(number)) return i;
        }
        
        return -1;
    }
}
