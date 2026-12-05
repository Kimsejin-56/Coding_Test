import java.util.*;

class Fruit{
    int kind, num;
    
    public Fruit(int kind, int num){
        this.kind=kind;
        this.num=num;
    }
    
    public String toString(){
        return kind+" "+num;
    }
}

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        Map<Integer, Integer> map=new HashMap<>();
        List<Fruit> list=new ArrayList<>();
        
        for(int i=0; i<tangerine.length; i++){
            map.put(tangerine[i], map.getOrDefault(tangerine[i], 0)+1);
        }  
        
        for(int key : map.keySet()){
            list.add(new Fruit(key, map.get(key)));
        }
        
        list.sort((a, b) -> b.num-a.num);
        
        for(Fruit f : list){
            k-=f.num;
            answer++;
            
            if(k<=0) break;
        }
        
        return answer;
    }
}