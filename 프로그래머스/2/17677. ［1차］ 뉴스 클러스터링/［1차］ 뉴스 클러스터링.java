import java.util.*;

class Solution {
    public int solution(String str1, String str2) {
        String s1=str1.toLowerCase();
        String s2=str2.toLowerCase();
        Map<String, Integer> map1=makeMap(s1);
        Map<String, Integer> map2=makeMap(s2);

        int intersection=0;
        int union=0;
        Set<String> set=new HashSet<>(map1.keySet());
        set.addAll(map2.keySet());
        for(String s : set){
            intersection+=Math.min(map1.getOrDefault(s, 0), map2.getOrDefault(s, 0));
            union+=Math.max(map1.getOrDefault(s, 0), map2.getOrDefault(s, 0));
        }

        double d;
        if(intersection==0 && union==0) d=1;
        else d=(double)intersection/union;

        return (int)Math.floor(d*65536);
    }

    public Map<String, Integer> makeMap(String s){
        Map<String, Integer> map=new HashMap<>();
        for(int i=0; i<s.length()-1; i++){
            String tmp=s.substring(i, i+2);
            boolean pass=false;
            for(char c : tmp.toCharArray()){
                if(Character.isAlphabetic(c)) continue;

                pass=true;
                break;
            }

            if(!pass) map.put(tmp, map.getOrDefault(tmp, 0)+1);
        }
        return map;
    }
}