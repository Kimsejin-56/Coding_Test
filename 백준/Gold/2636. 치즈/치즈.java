import java.util.*;

public class Main {
	static int n, m, t;
	static int[][] board;
	static int[] dx= {-1, 0, 1, 0};
	static int[] dy= {0, -1, 0, 1};
	
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	n=sc.nextInt();
    	m=sc.nextInt();
    	board=new int[n][m];
    	t=1;
    	int prev=0;
    	
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			board[i][j]=sc.nextInt();
    		}
    	}
    	
    	while(true) {
    		int cnt=cnt();
    		
    		if(cnt==0) break;
    		
    		prev=cnt;
    		t++;
    	}
    	
    	System.out.println(t-1);
    	System.out.println(prev);
    }
    
    static int cnt() {
    	boolean[][] visited=new boolean[n][m];
    	Queue<int[]> q=new ArrayDeque<>();
    	visited[0][0]=true;
    	q.offer(new int[] {0, 0});
    	int cnt=0;
    	
    	while(!q.isEmpty()) {
    		int[] cur=q.poll();
    		
    		for(int d=0; d<4; d++) {
    			int nx=cur[0]+dx[d];
    			int ny=cur[1]+dy[d];
    			
    			if(nx>=0 && ny>=0 && nx<n && ny<m && !visited[nx][ny]) {
    				visited[nx][ny]=true;
    				
    				if(board[nx][ny]==1) {
    					board[nx][ny]=0;
    					cnt++;
    				}else {
    					q.offer(new int[] {nx, ny});
    				}
    			}
    		}
    	}
    	
    	return cnt;
    }
}