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

        for(int i=0; i<wires.length; i++){
            int[] wire = wires[i];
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
        boolean[] visited=new boolean[n+1];
        int cnt1=bfs(1, visited);
        int cnt2=0;

        for(int i=1; i<=visited.length; i++){
            if(visited[i]) continue;

            cnt2=bfs(i, visited);
            break;
        }

        return Math.abs(cnt1-cnt2);
    }

    public int bfs(int start, boolean[] visited){
        Queue<Integer> q=new ArrayDeque<>();
        Set<Integer> set=new HashSet<>();
        visited[start]=true;
        q.offer(start);
        set.add(start);

        while(!q.isEmpty()){
            int num=q.poll();
            for(int i : connect.get(num)){
                if(visited[i]) continue;

                q.offer(i);
                visited[i]=true;
                set.add(i);
            }
        }

        return set.size();
    }
}