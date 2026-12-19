import java.util.*;

class Point{
    int x, y, d;

    public Point(int x, int y, int d){
        this.x=x;
        this.y=y;
        this.d=d;
    }
    
    public void oSpin() {
    	d-=1;
    	if(d<0) d=3;
    }

    public String toString(){
        return x+" "+y+" "+d;
    }
}

public class Main {
    static int n, m, answer;
    static int[][] board;
    static int[] dx= {-1, 0, 1, 0};
    static int[] dy= {0, 1, 0, -1};
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        m=sc.nextInt();
        board=new int[n][m];
        Point robot=new Point(sc.nextInt(),sc.nextInt(),sc.nextInt());
        
        for(int i=0; i<n; i++) {
        	for(int j=0; j<m; j++) {
        		board[i][j]=sc.nextInt();
        	}
        }
        
        clean(robot);
       
        System.out.println(answer);
        
    }
    
    static void clean(Point p) {
    	while(true) {
    		if(board[p.x][p.y]==0) {
        		board[p.x][p.y]=2;
        		answer++;
        	}
    		
    		boolean move=false;
    		
        	for(int i=0; i<4; i++) {
        		p.oSpin();
            	int nx=p.x+dx[p.d];
            	int ny=p.y+dy[p.d];
            		
            	if(isRange(nx, ny) && board[nx][ny]==0) {
            		p.x=nx;
            		p.y=ny;
            		move=true;
            		break;
            	}
        	}
        	
        	if(move) continue;
        	
        	
        	int dir=0;
        	if(p.d==0) dir=2;
        	else if(p.d==2) dir=0;
        	else if(p.d==1) dir=3;
        	else if(p.d==3) dir=1;
        		
        	int nx=p.x+dx[dir];
        	int ny=p.y+dy[dir];
        		
        	if(!isRange(nx, ny) || board[nx][ny]==1) return;
        		
        	p.x=nx;
        	p.y=ny;
    	}
    }
    
    static boolean isRange(int x, int y) {
    	return x>=0 && y>=0 && x<n && y<m;
    }
}