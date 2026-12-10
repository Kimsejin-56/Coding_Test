import java.util.*;

class Solution {
    static List<List<Integer>> connect;
    public int solution(int n, int[][] wires) {
        int answer = Integer.MAX_VALUE;
        connect=new ArrayList<>();
        for(int i=0; i<=n; i++){
            connect.add(new ArrayList<>());
        }

        for(int[] arr : wires){
            connect.get(arr[0]).add(arr[1]);
            connect.get(arr[1]).add(arr[0]);
        }

        for(int[] wire : wires){
            int con1=wire[0];
            int con2=wire[1];

            connect.get(con1).remove(Integer.valueOf(con2));
            connect.get(con2).remove(Integer.valueOf(con1));

            answer=Math.min(answer, calc(n));

            connect.get(con1).add(con2);
            connect.get(con2).add(con1);
        }

        return answer;
    }

    public int calc(int n){
        int cnt1=bfs(1);
        int cnt2=n-cnt1;
        return Math.abs(cnt1-cnt2);
    }

    public int bfs(int start){
        Queue<Integer> q=new ArrayDeque<>();
        Set<Integer> set=new HashSet<>();
        q.offer(start);
        set.add(start);

        while(!q.isEmpty()){
            int num=q.poll();
            for(int i : connect.get(num)){
                if(set.add(i)) q.offer(i);
            }
        }

        return set.size();
    }
}