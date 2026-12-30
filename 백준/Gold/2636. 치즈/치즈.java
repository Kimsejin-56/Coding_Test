import java.util.*;

public class Main {
	static int n, m, t;
	static int[][] board;
	static int[] dx= {-1, 0, 1, 0};
	static int[] dy= {0, -1, 0, 1};
	static Map<Integer, Integer> cnt;
	
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	n=sc.nextInt();
    	m=sc.nextInt();
    	board=new int[n][m];
    	cnt=new HashMap<>();
    	
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			board[i][j]=sc.nextInt();
    		}
    	}
    	
    	count();
    	t=1;
    	
    	while(true) {
    		findHole();
    		deleteCheese();
    		count();
    		if(cnt.get(t)==0) break;
    		t++;
    	}
    	
    	System.out.println(t);
    	System.out.println(cnt.get(t-1));
    }
    
    static void count() {
    	int count=0;
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			if(board[i][j]==1) count++;
    		}
    	}
    	cnt.put(t, count);
    }
    
    static void deleteCheese() {
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			if(board[i][j]==1) {
    				for(int d=0; d<4; d++) {
    					int nx=i+dx[d];
    					int ny=j+dy[d];
    					
    					if(nx>=0 && ny>=0 && nx<n && ny<m && board[nx][ny]==0) {
    						board[i][j]=2;
    						break;
    					}
    				}
    			}
    		}
    	}
    	
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			if(board[i][j]==2) board[i][j]=0;
    		}
    	}
    }
    
    static void findHole() {
    	boolean[][] visited=new boolean[n][m];
    	bfs(visited);
    	
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			if(board[i][j]==0 && !visited[i][j]) board[i][j]=3;
    		}
    	}
    }
    
    static void bfs(boolean[][] visited) {
    	Queue<int[]> q=new ArrayDeque<>();
    	visited[0][0]=true;
    	board[0][0]=0;
    	q.offer(new int[] {0, 0});
    	
    	while(!q.isEmpty()) {
    		int[] cur=q.poll();
    		
    		for(int d=0; d<4; d++) {
    			int nx=cur[0]+dx[d];
    			int ny=cur[1]+dy[d];
    			
    			if(nx>=0 && ny>=0 && nx<n && ny<m && board[nx][ny]!=1 && !visited[nx][ny]) {
    				visited[nx][ny]=true;
    				board[nx][ny]=0;
    				q.offer(new int[] {nx, ny});
    			}
    		}
    	}
    }
}