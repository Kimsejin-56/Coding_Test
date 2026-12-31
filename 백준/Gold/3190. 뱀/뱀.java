import java.util.*;

class Snake{
	int x, y, dir;
	boolean crash;
	
	public Snake(int x, int y, int dir) {
		this.x=x;
		this.y=y;
		this.dir=dir;
	}
	
	public Snake(int x, int y) {
		this.x=x;
		this.y=y;
	}
	
	public void right() {
		dir++;
		if(dir==4) dir=0;
	}
	
	public void left() {
		dir--;
		if(dir==-1) dir=3;
	}
	
	public String toString() {
		return x+" "+y+" "+dir;
	}
}

class Info{
	int time;
	String dir;
	
	public Info(int time, String dir) {
		this.time=time;
		this.dir=dir;
	}
	
	public String toString() {
		return time+" "+dir;
	}
}

public class Main {
	static int n, k, l, t;
	static int[][] board;
	static int[] dx= {-1, 0, 1, 0};
	static int[] dy= {0, 1, 0, -1};
	static Snake head;
	static Queue<Info> q;
	static List<Snake> tails;
	static Info info;
	
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	n=sc.nextInt();
    	board=new int[n][n];
    	t=0;
    	
    	k=sc.nextInt();
    	for(int i=0; i<k; i++) {
    		int x=sc.nextInt()-1;
    		int y=sc.nextInt()-1;
    		board[x][y]=1;
    	}
    	
    	l=sc.nextInt();
    	q=new ArrayDeque<>();
    	for(int i=0; i<l; i++) {
    		q.offer(new Info(sc.nextInt(), sc.next()));
    	}
    	
    	head=new Snake(0, 0, 1);
    	tails=new ArrayList<>();
    	
    	info=q.poll();
    	
    	while(true) {
    		head.crash=false;
    		int tx=0, ty=0;
    		if(!tails.isEmpty()) {
    			tx=tails.get(tails.size()-1).x;
    			ty=tails.get(tails.size()-1).y;
    		}else {
    			tx=head.x;
    			ty=head.y;
    		}
    		
    		move();
    		if(exit()) break;
    		addTail(tx, ty);
    		t++;
    	}
    	
    	System.out.println(t+1);
    }
    
    static void move() {
    	if(t==info.time) {
    		if(info.dir.equals("D")) head.right();
    		else head.left();
        	
    		if(!q.isEmpty())info=q.poll();
    	}
    	
    	int px=head.x;
    	int py=head.y;
    	
    	head.x+=dx[head.dir];
    	head.y+=dy[head.dir];
    	
    	if(isCrash()) head.crash=true;
    	
    	
    	for(int i=tails.size()-1; i>=1; i--) {
    		Snake cur=tails.get(i);
    		Snake next=tails.get(i-1);
    		cur.x=next.x;
    		cur.y=next.y;
    	}
    	
    	if(!tails.isEmpty()) {
    		tails.get(0).x=px;
        	tails.get(0).y=py;
    	}
    }
    
    static boolean exit() {
    	int x=head.x;
    	int y=head.y;
    	
    	if(x<0 || y<0 || x>=n || y>=n) return true;
    	if(head.crash) return true;
    	
    	return false;
    }
    
    static boolean isCrash() {
    	for(Snake s :tails) {
    		if(head.x==s.x && head.y==s.y) return true;
    	}
    	return false;
    }
    
    static void addTail(int tx, int ty) {
    	int x=head.x;
    	int y=head.y;
    	
    	if(board[x][y]==1) {
    		board[x][y]=0;
    		tails.add(new Snake(tx, ty));
    	}
    }
}