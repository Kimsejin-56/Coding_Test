import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        int idx=people.length-1;
        Arrays.sort(people);
        
        for(int i=0; i<people.length; i++){
            if(people[i]==0) continue;
            boolean pass=false;
            
            while(i<idx){
                if(people[idx]==0){
                    idx--;
                    continue;
                }
                
                if(people[i]+people[idx]<=limit){
                    answer++;
                    people[idx]=0;
                    idx--;
                    pass=true;
                    break;
                }else{
                    idx--;
                }
            }
            
            if(pass) continue;
            
            answer++;
        }
        
        return answer;
    }
}