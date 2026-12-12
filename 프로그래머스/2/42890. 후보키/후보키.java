import java.util.*;

class Solution {
    static List<String> list;
    
    public int solution(String[][] relation) {
        int answer = 0;
        list=new ArrayList<>();
        int len=relation[0].length;
        
        for(int i=1; i<=len; i++){
            dfs(0, 0, new int[i], len, relation);
        }
        
        return list.size();
    }
    
    public void dfs(int depth, int start, int[] arr, int len, String[][] relation){
        if(depth==arr.length){
            if(isAnswer(relation, arr)) {
                String str="";
                for(int i=0; i<arr.length; i++){
                    str+=arr[i];
                    if(i!=arr.length-1) str+=":";
                }
                
                for(String s : list){
                    String[] strs=s.split(":");
                    int cnt=0;
                    
                    for(String c : strs){
                        if(str.contains(c)) cnt++;
                    }
                    
                    if(cnt==strs.length) return;
                }
                
                list.add(str);
            }
            return;
        }
        
        for(int i=start; i<len; i++){
            arr[depth]=i;
            dfs(depth+1, i+1, arr, len, relation);
        }
    }
    
    public boolean isAnswer(String[][] relation, int[] arr){
        Map<String, Integer> map=new HashMap<>();
        for(int i=0; i<relation.length; i++){
            String[] row=relation[i];
            String str="";
            
            for(int j=0; j<arr.length; j++){
                str+=row[arr[j]];
                if(j!=arr.length-1) str+=":";
            }
            
            map.put(str, map.getOrDefault(str, 0)+1);
            if(map.get(str)>1) return false;
        }
        return true;    
    }
}