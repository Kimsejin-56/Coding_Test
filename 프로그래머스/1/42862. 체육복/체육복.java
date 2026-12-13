import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        List<Integer> lostList=new ArrayList<>();
        List<Integer> reserveList=new ArrayList<>();
        
        for(int num : lost){
            lostList.add(num);
        }
        
        for(int num : reserve){
            reserveList.add(num);
        }
        
        for(int num : lost){
            if(!reserveList.contains(num)) continue;
            
            lostList.remove(Integer.valueOf(num));
            reserveList.remove(Integer.valueOf(num));
        }
        
        Collections.sort(lostList);
        Collections.sort(reserveList);
        
        for(Integer num : reserveList){
            if(lostList.remove(Integer.valueOf(num-1))) continue;
            
            lostList.remove(Integer.valueOf(num+1));
        }
                
        return n-lostList.size();
    }
}