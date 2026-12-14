import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        Deque<int[]> q=new ArrayDeque<>();
        int sum=0;
        int t=0;
        
        for(int i=0; i<truck_weights.length; i++){
            t++;
            int w=truck_weights[i];
            
            if(!q.isEmpty() && t-q.peek()[1]>=bridge_length){
                sum-=q.poll()[0];
            }
            
            if(sum+w<=weight){
                sum+=w;
                q.offer(new int[]{w, t});
            }else i--;
        }

        
        return t+bridge_length;
    }
}