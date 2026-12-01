import java.util.*;

class Solution {
    static Map<String, Integer> map;
    
    public List<String> solution(String[] orders, int[] course) {
        List<String> answer=new ArrayList<>();
        
        for(int size : course){
            int max=0;
            map=new HashMap<>();
        
            for(String order : orders){
                if(order.length()<size) continue;
                
                char[] chars=order.toCharArray();
                Arrays.sort(chars);
                dfs(0, 0, new char[size], chars);
            }
            
            for(String key : map.keySet()){
                max=Math.max(max, map.get(key));
            }
            
            if(max<2) continue;
            
             for(String key : map.keySet()){
                if(max==map.get(key)) answer.add(key);
            }
        }
        
        Collections.sort(answer);
        
        return answer;
    }
    
    public void dfs(int start, int depth, char[] arr, char[] chars){
        if(depth==arr.length){
            String key=new String(arr);
            map.put(key, map.getOrDefault(key, 0)+1);
            return;
        }
        
        for(int i=start; i<chars.length; i++){
            arr[depth]=chars[i];
            dfs(i+1, depth+1, arr, chars);
        }
    }
}