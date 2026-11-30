import java.util.*;

//8:45
class Solution {
    public List<Integer> solution(int[] progresses, int[] speeds) {
        List<Integer> answer = new ArrayList<>();
        int days[]=new int[progresses.length];
        int idx=0;
        
        for(int i=0; i<progresses.length; i++){
            int progress=progresses[i];
            int speed=speeds[i];
            
            days[i]=calc(progress, speed);
        }
        
        int i=0;
        while(i<days.length){
            idx=i+1;
            int cnt=1;
            while(idx<days.length && days[i]>=days[idx]){
                cnt++;
                idx++;
            }
            
            answer.add(cnt);
            i=idx;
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