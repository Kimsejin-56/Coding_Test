import java.util.*;

class Solution {
    public int solution(String name) {
        int answer = 0;
        String str="";
        List<Integer> list = new ArrayList<>();
        for(int i=0; i<name.length(); i++){
            str+="A";

            if(name.charAt(i)!='A') list.add(i);
        }

        for(int i=0; i<name.length(); i++){
            char cur=str.charAt(i);
            char goal=name.charAt(i);
            answer+=getCount(goal, cur);
        }
        
        if(!list.isEmpty()) answer+=getCount(list, name.length());

        return answer;
    }

    public int getCount(char goal, char cur){
        int up=goal-cur;
        int down='Z'-goal+1;
        return Math.min(up, down);
    }

    public int getCount(List<Integer> list, int len){
        int move=Integer.MAX_VALUE;
        int[] arr=new int[4];
        int first=list.get(0);
        int last=list.get(list.size()-1);

        arr[0]=last;
        arr[1]=len-first;
        arr[2]=Integer.MAX_VALUE;
        arr[3]=Integer.MAX_VALUE;

        for(int i=0; i<list.size()-1; i++){
            int dis=list.get(i)*2+len-list.get(i+1);
            arr[2]=Math.min(dis, arr[2]);
        }

        for(int i=list.size()-1; i>0; i--){
            int dis=list.get(i-1)+(len-list.get(i))*2;
            arr[3]=Math.min(dis, arr[3]);
        }

        for(int num : arr){
            move=Math.min(move, num);
        }

        return move;
    }
}