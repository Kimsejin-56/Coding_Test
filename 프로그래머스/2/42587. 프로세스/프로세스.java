import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        int[] exit=new int[priorities.length];
        int idx=0;
        Queue<int[]> q=new ArrayDeque<>();
        for(int i=0; i<priorities.length; i++){
            q.offer(new int[]{priorities[i], i});
        }

        while(!q.isEmpty()){
            int[] arr=q.poll();
            if(isOut(q, arr[0])){
                exit[idx++]=arr[1];
                continue;
            }
            q.offer(arr);
        }

        for(int i=0; i<exit.length; i++){
            if(location==exit[i]) {
                answer=i+1;
                break;
            }
        }

        return answer;
    }

    public boolean isOut(Queue<int[]> q, int num){
        for(int[] p : q){
            if(num<p[0]) return false;
        }
        return true;
    }
}