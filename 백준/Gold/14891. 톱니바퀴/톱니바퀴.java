import java.util.*;

public class Main {
	static int n;
	static List<List<Integer>> list;
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	list=new ArrayList<>();
    	int answer=0;
    	
    	for(int i=0; i<4; i++) {
    		list.add(new ArrayList<>());
    		String input=sc.nextLine();
    		for(int j=0; j<8; j++) {
    			list.get(i).add(Integer.parseInt(String.valueOf(input.charAt(j))));
    		}
    	}
    	
    	n=sc.nextInt();
    	for(int i=0; i<n; i++) {
    		int num=sc.nextInt()-1;
    		int dir=sc.nextInt();
    		
    		boolean[] diff=new boolean[3];
    		if(list.get(0).get(2)!=list.get(1).get(6)) diff[0]=true;
        	if(list.get(1).get(2)!=list.get(2).get(6)) diff[1]=true;
        	if(list.get(2).get(2)!=list.get(3).get(6)) diff[2]=true;
    		
    		spin(num, dir, new boolean[4], diff);
    	}
    	
    	for(int i=0; i<4; i++) {
    		answer+=list.get(i).get(0)*Math.pow(2, i);
    	}
    	
    	System.out.println(answer);
    }
    
    static void spin(int num, int dir, boolean[] visited, boolean[] diff) {
    	visited[num]=true;
    	
    	if(dir==1) {
    		dir(num);
    		if(num-1>=0 && diff[num-1] && !visited[num-1]) spin(num-1, -1, visited, diff);
    		if(num+1<4 && diff[num] && !visited[num+1]) spin(num+1, -1, visited, diff);
    	}else {
    		odir(num);
    		if(num-1>=0 && diff[num-1] && !visited[num-1]) spin(num-1, 1, visited, diff);
    		if(num+1<4 && diff[num] && !visited[num+1]) spin(num+1, 1, visited, diff);
    	}
    }
    
    static void dir(int num) {
    	int del=list.get(num).get(7);
    	list.get(num).remove(7);
    	list.get(num).add(0, del);
    }
    
    static void odir(int num) {
    	int del=list.get(num).get(0);
    	list.get(num).remove(0);
    	list.get(num).add(del);
    }
}