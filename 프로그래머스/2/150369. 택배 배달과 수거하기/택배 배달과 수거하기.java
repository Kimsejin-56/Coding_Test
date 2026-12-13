import java.util.*;

class Solution {
    public long solution(int cap, int n, int[] deliveries, int[] pickups) {
        long answer = 0;
        int dend=n-1;
        int pend=n-1;
        
        while(dend>=0){
            if(deliveries[dend]==0) dend--;
            else break;
        }
        
        
        while(pend>=0){
            if(pickups[pend]==0) pend--;
            else break;
        }
        
        while(Math.max(dend, pend)>=0){
            int dis1=dend+1;
            int dis2=pend+1;
            int rest=cap;
            while(dend>=0 && rest>=0){
                rest-=deliveries[dend--];
            } 
            
            if(rest<0) {
                dend++;
                deliveries[dend]=Math.abs(rest);
            }
            
            rest=cap;
            while(pend>=0 && rest>=0){
                rest-=pickups[pend--];
            }
            
            if(rest<0) {
                pend++;
                pickups[pend]=Math.abs(rest);
            }
            
            answer+=Math.max(dis1, dis2);
        }
              
        return answer*2;
    }
}