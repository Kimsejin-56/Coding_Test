import java.util.*;

class Solution {
    public int solution(String str1, String str2) {
        int answer = 0;
        String s1=str1.toLowerCase();
        String s2=str2.toLowerCase();
        Map<String, Integer> map1=new HashMap<>();
        Map<String, Integer> map2=new HashMap<>();

        for(int i=0; i<s1.length()-1; i++){
            String tmp=s1.substring(i, i+2);
            boolean pass=false;
            for(char c : tmp.toCharArray()){
                if(Character.isAlphabetic(c)) continue;

                pass=true;
                break;
            }

            if(!pass) map1.put(tmp, map1.getOrDefault(tmp, 0)+1);
        }

        for(int i=0; i<s2.length()-1; i++){
            String tmp=s2.substring(i, i+2);
            boolean pass=false;
            for(char c : tmp.toCharArray()){
                if(Character.isAlphabetic(c)) continue;

                pass=true;
                break;
            }

            if(!pass) map2.put(tmp, map2.getOrDefault(tmp, 0)+1);
        }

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

        answer=(int)Math.floor(d*65536);

        return answer;
    }
}