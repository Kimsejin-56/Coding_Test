import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        List<Integer> lList=new ArrayList<>();
        List<Integer> rList=new ArrayList<>();
        
        for(int num : lost){
            lList.add(num);
        }

        for(int num : reserve){
            rList.add(num);
        }
        
        for(Integer num : new ArrayList<>(lList)){
            if(rList.contains(num)){
                lList.remove(num);
                rList.remove(num);
            }
        }
        
        
        lList.sort((a,b) -> a-b);
        rList.sort((a,b) -> a-b);
        
        for(int num : rList){
            if(lList.contains(num-1)){
                lList.remove(Integer.valueOf(num-1));
                continue;
            }
            
            if(lList.contains(num+1)){
                lList.remove(Integer.valueOf(num+1));
            }
        }
        
        return n-lList.size();
    }
}