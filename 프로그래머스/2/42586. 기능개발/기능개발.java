import java.util.*;

class Solution {
    public List<Integer> solution(int[] progresses, int[] speeds) {
        List<Integer> answer = new ArrayList<>();
        Queue<Integer> q=new ArrayDeque<>();
        
        for(int i=0; i<progresses.length; i++){
            int progress=progresses[i];
            int speed=speeds[i];
            
            q.offer(calc(progress, speed));
        }
        
        while(!q.isEmpty()){
            int day=q.poll();
            int cnt=1;
            
            while(!q.isEmpty() && day>=q.peek()){
                q.poll();
                cnt++;
            }
            
            answer.add(cnt);
        }
        
        return answer;
    }
    
    public int calc(int progress, int speed){
        int rest=100-progress;
        int day=rest/speed;
        
        if(rest%speed!=0) day++;
        
        return day;
    }
}