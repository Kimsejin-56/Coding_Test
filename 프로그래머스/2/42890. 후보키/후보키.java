import java.util.*;

class Solution {
    static List<Set<Integer>> list;
    
    public int solution(String[][] relation) {
        list=new ArrayList<>();
        int len=relation[0].length;
        
        for(int i=1; i<=len; i++){
            dfs(0, 0, new int[i], len, relation);
        }
        
        return list.size();
    }
    
    public void dfs(int depth, int start, int[] arr, int len, String[][] relation){
        if(depth==arr.length){
            Set<Integer> cur=new HashSet<>();
            for(int num : arr){
                cur.add(num);
            }
            
            for(Set<Integer> set : list){
                if(cur.containsAll(set)) return;
            }
            
            if(isAnswer(relation, arr)) list.add(cur);
            
            return;
        }
        
        for(int i=start; i<len; i++){
            arr[depth]=i;
            dfs(depth+1, i+1, arr, len, relation);
        }
    }
    
    public boolean isAnswer(String[][] relation, int[] arr){
        Set<String> set=new HashSet<>();
        for(String[] row : relation){
            String str="";
            
            for(int num : arr){
                str+=row[num]+":";
            }
            
            if(!set.add(str)) return false;
        }
        return true;    
    }
}