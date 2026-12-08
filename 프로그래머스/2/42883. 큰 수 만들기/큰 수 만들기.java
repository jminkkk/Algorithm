import java.util.*;

class Solution {
    public String solution(String number, int k) {
        String answer = "";

        int targetLen = number.length() - k;
        Deque<Integer> dq = new LinkedList<>();
        dq.addLast(number.charAt(0) - '0');
        int idx = 1;
        
        while (idx < number.length()) {
            // 이전 값들을 현재 값으로 갱신
            
            if (!dq.isEmpty() 
                && dq.peekLast() < (number.charAt(idx) - '0')
                && (dq.size() - 1) + (number.length() - idx) >= targetLen) {
                // 현재 값이 이전 값보다 크고
                // 이전 값을 제거해도 남은 값들로 길이가 채워질 수 있을 때
                while (!dq.isEmpty()
                       && dq.peekLast() < (number.charAt(idx) - '0')
                       && (dq.size() - 1) + (number.length() - idx) >= targetLen) {
                    dq.removeLast();
                } 
                
                dq.addLast(number.charAt(idx++) - '0');
            } else {
                dq.addLast(number.charAt(idx++) - '0');
            } 
        }
        
        while (!dq.isEmpty() && answer.length() < targetLen) {
            answer += String.valueOf(dq.removeFirst());
        }
        
        return answer;
    }
}

// 1924
// 디큐로 이전 값이 지금 값보다 작다면 removeLast + addLast
    // 크거나 같다면 addLast
    // 남은 탐색 대상이 추가해야 하는 글자수보다 작다면 addLast
// 전체 돌렸는데 디큐 길이가 number -k 보다 크면 removeLast
// 1231234 (7 - 3 = 4만큼)
// 23