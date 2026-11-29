import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        Queue<Character> q=new ArrayDeque<>();
        
        for(int i=0; i<s.length(); i++){
            char c=s.charAt(i);
            q.offer(c);
        }
        
        for(int i=0; i<s.length(); i++){
            if(isValid(q)) answer++;
            
            char c=q.poll();
            q.offer(c);
        }
        
        return answer;
    }
    
    public boolean isValid(Queue<Character> q){
        Deque<Character> stack=new ArrayDeque<>();
        
        for(char c : q){
            if(c==')') {
                if(stack.isEmpty()) return false;
                char pop=stack.pop();
                if(pop!='(') return false;
            } else if(c=='}') {
                if(stack.isEmpty()) return false;
                char pop=stack.pop();
                if(pop!='{') return false;
            } else if(c==']') {
                if(stack.isEmpty()) return false;
                char pop=stack.pop();
                if(pop!='[') return false;
            }else stack.push(c);
        }
        
        if(!stack.isEmpty()) return false;
        return true;
    }
}