import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        Map<Integer, Integer> right=new HashMap<>();
        Map<Integer, Integer> left=new HashMap<>();

        for(int i=0; i<topping.length; i++){
            right.put(topping[i], right.getOrDefault(topping[i], 0)+1);
        }

        for(int i=0; i<topping.length; i++){
            int t=topping[i];
            int cnt=right.get(t);

            right.put(t, cnt-1);
            left.put(t, left.getOrDefault(t, 0)+1);

            if(right.get(t)<=0) right.remove(t);

            if(left.size()==right.size()) answer++;
        }

        return answer;
    }
}