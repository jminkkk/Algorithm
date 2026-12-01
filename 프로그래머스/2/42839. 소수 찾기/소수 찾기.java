import java.util.*;

class Solution {
    Set<Integer> primeNumbers = new HashSet<>();
    
    public int solution(String numbers) {
        int answer = 0;

        char[] arr = numbers.toCharArray();
        for (int i = 1; i <= arr.length; i++) {
            makePrimeNumber(i, arr, new boolean[arr.length], 0, 0);
        }
        
        int cnt = 0;
        for (int now: primeNumbers) {
            if (isPrime(now)) cnt++;
        }
        return cnt;
    }
    
    private void makePrimeNumber(int len, char[] nums, boolean[] visited, int now, int depth) {
        if (depth == len) {
            primeNumbers.add(now);
            return;
        }
        
        for (int i = 0; i < nums.length; i++) {
            if (visited[i]) continue;
            if (depth == 0 && nums[i] == '0') continue;
            
            visited[i] = true;
            int newNum = now * 10 + (nums[i] - '0');
            makePrimeNumber(len, nums, visited, newNum, depth + 1);
            visited[i] = false;
        }
    }
    
    private boolean isPrime(int num) {
        if (num < 2) return false;
        
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) return false;
        }
        
        return true;
    }
}

// 숫자를 붙혀 소수를 만들기

// 1. 한자리 숫자로 쪼개기  O(numbers.length)
// 2. DFS 숫자 조합 만들기  O()
    // 만들어야 하는 숫자
        // 길이는 1 ~ 7
        // 주어진 한자리 숫자들로 구성
    // 만들어진 길이보다 길이가 작다면 현재 숫자 붙히거나 말거나 2가지 액션
        // 숫자들 붙힐 때, 0으로 시작은 불가능
// 3. 처음 만들어진 숫자 + 소수인지 판별  O(numbers.length)
    // 제곱이 되는 숫자가 있는지

// 17 -> 1 7 17 71