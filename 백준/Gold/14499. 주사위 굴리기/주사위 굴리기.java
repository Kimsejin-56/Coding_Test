import java.util.*;

class Point{
	int x, y;
	int top, bottom, n, s, w, e;
	
	public Point(int x, int y) {
		this.x=x;
		this.y=y;
	}
}

public class Main {
    static int n, m, k;
    static int[] dx= {0, 0, -1, 1};
    static int[] dy= {1, -1, 0, 0};
    
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	n=sc.nextInt();
    	m=sc.nextInt();
    	Point p=new Point(sc.nextInt(), sc.nextInt());
    	k=sc.nextInt();
    	int[][] board=new int[n][m];
    	
    	for(int i=0; i<n; i++) {
    		for(int j=0; j<m; j++) {
    			board[i][j]=sc.nextInt();
    		}
    	}
    	
    	for(int i=0; i<k; i++) {
    		int command=sc.nextInt()-1;
    		int nx=p.x+dx[command];
    		int ny=p.y+dy[command];
    		
    		if(nx<0 || ny<0 || nx>=n || ny>=m) continue;
    		
    		spin(command, p);
    		if(board[nx][ny]!=0) {
    			p.bottom=board[nx][ny];
    			board[nx][ny]=0;
    		}else {
    			board[nx][ny]=p.bottom;
    		}
    		
    		System.out.println(p.top);
    		
    		p.x=nx;
    		p.y=ny;
    	}
    }
    
    static void spin(int c, Point p) {
    	int tmp=0;
    	if(c==0) {
    		tmp=p.e;
    		p.e=p.top;
    		p.top=p.w;
    		p.w=p.bottom;
    		p.bottom=tmp;
    	}else if(c==1) {
    		tmp=p.w;
    		p.w=p.top;
    		p.top=p.e;
    		p.e=p.bottom;
    		p.bottom=tmp;
    	}else if(c==2) {
    		tmp=p.s;
    		p.s=p.top;
    		p.top=p.n;
    		p.n=p.bottom;
    		p.bottom=tmp;
    	}else {
    		tmp=p.n;
    		p.n=p.top;
    		p.top=p.s;
    		p.s=p.bottom;
    		p.bottom=tmp;
    	}
    }
}