import java.util.*;

class Solution {
    public int solution(int[] players, int m, int k) {
        int answer = 0;
        int t=0;
        int server=0;
        Queue<int[]> q=new ArrayDeque<>();

        for(int i=0; i<players.length; i++){
            int player=players[i];
            int plus=player/m;

            while(!q.isEmpty() && t-q.peek()[1]>=k){
                server-=q.poll()[0];
            }

            if(plus>0 && server<plus){
                int ps=plus-server;
                answer+=ps;
                server+=ps;
                q.offer(new int[]{ps, t});
            }

            t++;
        }

        return answer;
    }
}