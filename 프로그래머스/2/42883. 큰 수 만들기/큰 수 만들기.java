import java.util.*;

//19 31:
class Solution {
    public String solution(String number, int k) {
        Deque<Character> stack=new ArrayDeque<>();
        
        for(char num : number.toCharArray()){
            
            while(k>0 && !stack.isEmpty() && num>stack.peek()){
                stack.pop();
                k--;
            }
            
            stack.push(num);
        }
        
        while(k>0){
            stack.pop();
            k--;
        }
        
        char[] answer=new char[stack.size()];
        for(int i=answer.length-1; i>=0; i--) {
            answer[i]=stack.pop();
        }
        
        return new String(answer);
    }
}