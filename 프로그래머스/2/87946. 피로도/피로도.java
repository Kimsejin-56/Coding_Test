import java.util.*;

class Solution {
    static int answer;
    public int solution(int k, int[][] dungeons) {
        answer = -1;
        int len=dungeons.length;

        dfs(0, len, new int[len], new boolean[len], k, dungeons);

        return answer;
    }

    public void dfs(int depth, int len, int[] arr, boolean[] visited, int k, int[][] dungeons){
        if(depth==len){
            answer=Math.max(answer, clac(k, dungeons, arr));
        }else {
            for(int i=0; i<arr.length; i++){
                if(visited[i]) continue;

                visited[i]=true;
                arr[depth]=i;
                dfs(depth+1, len, arr, visited, k, dungeons);
                visited[i]=false;
            }
        }
    }

    public int clac(int k, int[][] dungeons, int[] arr){
        int cur=k;
        int cnt=0;
        for(int i=0; i< arr.length; i++){
            int [] dungeon=dungeons[arr[i]];

            if(cur<dungeon[0]) continue;

            cur-=dungeon[1];
            cnt++;
        }
        return cnt;
    }
}