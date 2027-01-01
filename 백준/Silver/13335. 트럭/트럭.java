import java.util.*;

class Truck{
	int w, t;
	
	public Truck(int w) {
		this.w=w;
		this.t=0;
	}
	
	public String toString() {
		return w+" "+t;
	}
}

public class Main {
	static int n, w, l, time;
	
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	n=sc.nextInt();
    	w=sc.nextInt();
    	l=sc.nextInt();
    	time=1;
    	
    	Queue<Truck> q=new ArrayDeque<>();
    	for(int i=0; i<n; i++) {
    		q.offer(new Truck(sc.nextInt()));
    	}
    	
    	List<Truck> bridge=new ArrayList<>(); 
    	int curW=0;
    	while(!q.isEmpty()) {
    		for(int i=0; i<bridge.size(); i++) {
    			Truck t=bridge.get(i);
    			if(t.t==w) {
    				bridge.remove(i);
    				i--;
    				curW-=t.w;
    			}
    		}
    		
    		Truck truck=q.peek();
    		if(truck!=null && curW+truck.w<=l) {
    			curW+=truck.w;
    			bridge.add(q.poll());
    		}
    		
    		for(Truck t: bridge) {
    			t.t++;
    		}
    		
    		time++;
    	}
    	
    	time+=w-bridge.get(bridge.size()-1).t;
    	System.out.println(time);
    }
}