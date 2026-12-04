import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int[] arr) {
        List<Integer> stk = new ArrayList<>();

        for (int num : arr) {
            if (stk.isEmpty()) {
                stk.add(num);
            } else {
                int lastIdx = stk.size() - 1;
                if (stk.get(lastIdx) == num) {
                    stk.remove(lastIdx);
                } else {
                    stk.add(num);
                }
            }
        }

        if (stk.isEmpty()) {
            return new int[]{-1};
        }

        int[] answer = new int[stk.size()];
        for (int i = 0; i < stk.size(); i++) {
            answer[i] = stk.get(i);
        }
        return answer;
    }
}