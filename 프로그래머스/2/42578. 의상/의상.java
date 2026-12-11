import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        Map<String, Integer> typeAndCnt = new HashMap<>();
        for (String[] c: clothes) {
            int nowCnt = typeAndCnt.getOrDefault(c[1], 0);
            typeAndCnt.put(c[1], nowCnt + 1);
        }
        
        Set<String> types = typeAndCnt.keySet();
        if (types.size() == 1) {
            for (String t: types) return typeAndCnt.get(t);
        }
        
        int answer = 1;
        for (String t: types) {
            int cnt = typeAndCnt.get(t);
            answer *= (cnt + 1);
        }
        
        return answer - 1;
    }
}
// 