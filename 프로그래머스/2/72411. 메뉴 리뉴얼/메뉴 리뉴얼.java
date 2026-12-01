import java.util.*;

//7:12
class Solution {
    static int max;
    static List<Character> list;
    
    public List<String> solution(String[] orders, int[] course) {
        List<String> answer = new ArrayList<>();
        Set<Character> set=new HashSet<>();
        
        for(int i=0; i<orders.length; i++){
            String str=orders[i];
            for(int j=0; j<str.length(); j++){
                set.add(str.charAt(j));
            }
        }
        
        list=new ArrayList<>(set);
        System.out.println(list);
        for(int i=0; i<course.length; i++){
            max=0;
            answer.addAll(dfs(0, 0, new char[course[i]], orders, new ArrayList<>()));
        }
        
        Collections.sort(answer);
        
        return answer;
    }
    
    public List<String> dfs(int start, int depth, char[] arr, String[] orders, List<String> answer){
        if(depth==arr.length){
            int cnt=calc(orders, arr);
            
            if(cnt<2) return answer;
            if(cnt>max){
                max=cnt;
                answer.clear();
                answer.add(makeStr(arr));
            }else if(cnt==max) answer.add(makeStr(arr));
            
            return answer;
        }
        
        for(int i=start; i<list.size(); i++){
            arr[depth]=list.get(i);
            dfs(i+1, depth+1, arr, orders, answer);
        }
        
        return answer;
    }
    
    public int calc(String[] orders, char[] arr){
        int total=0;
        
        for(int i=0; i<orders.length; i++){
            int cnt=0;
            
            for(int j=0; j<arr.length; j++){
                if(orders[i].contains(String.valueOf(arr[j]))) cnt++;
            }
            
            if(cnt==arr.length) total++;
        }
        
        return total;
    }
    
    public String makeStr(char[] arr){
        String str="";
        for(char c : arr){
            str+=c;
        }
        return str;
    }
}