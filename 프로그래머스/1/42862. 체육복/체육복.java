import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = 0;
        Map<Integer, Integer> lmap=new HashMap<>();
        Map<Integer, Integer> rmap=new HashMap<>();
        
        for(int l : lost){
            lmap.put(l, 0);
        }
        
        for(int r : reserve){
            rmap.put(r, 0);
        }
        
        for(int key : new ArrayList<>(lmap.keySet())){
            if(rmap.get(key)==null) continue;
            
            rmap.remove(key);
            lmap.remove(key);
        }
        
        List<Integer> l=new ArrayList<>(lmap.keySet());
        List<Integer> r=new ArrayList<>(rmap.keySet());
        l.sort((a,b) -> a-b);
        r.sort((a,b) -> a-b);
        
        for(int num : r){
            if(l.contains(num-1)){
                l.remove(Integer.valueOf(num-1));
                continue;
            }
            
            if(l.contains(num+1)){
                l.remove(Integer.valueOf(num+1));
            }
        }
        
        return n-l.size();
    }
}