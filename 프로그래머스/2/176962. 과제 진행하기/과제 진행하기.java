import java.util.*;

class Task{
    String name;
    int start, time, remain;

    public Task(String name, int start, int time){
        this.name=name;
        this.start=start;
        this.time=time;
        this.remain=time;
    }

    public String toString(){
        return name+" "+start+" "+time;
    }
}

class Solution {
    public String[] solution(String[][] plans) {
        String[] answer = new String[plans.length];
        Deque<Task> stack=new ArrayDeque<>();
        List<Task> list=new ArrayList<>();
        int idx=0;

        for(String[] arr : plans){
            int t=getTime(arr[1]);
            list.add(new Task(arr[0], t, Integer.parseInt(arr[2])));
        }

        list.sort((a,b) -> a.start-b.start);
        System.out.println(list);

        for(int i=0; i<list.size()-1; i++){
            Task cur=list.get(i);
            Task next=list.get(i+1);
            int t=next.start-cur.start;

            if(t<=cur.time){
                cur.time-=t;
                if(cur.time==0) answer[idx++]=cur.name;
                else stack.push(cur);
            }else{
                t-=cur.time;
                answer[idx++]=cur.name;
                while(!stack.isEmpty() && t>0){
                    Task prev=stack.pop();
                    prev.time-=t;
                    if(prev.time<=0){
                        answer[idx++]=prev.name;
                        t=Math.abs(prev.time);
                        continue;
                    }

                    t=0;
                    stack.push(prev);
                }
            }
        }

        answer[idx++]=list.get(list.size()-1).name;
        while(!stack.isEmpty()){
            answer[idx++]=stack.pop().name;
        }

        return answer;
    }

    public int getTime(String time){
        int t=0;
        String[] arr=time.split(":");
        t+=Integer.parseInt(arr[0])*60;
        t+=Integer.parseInt(arr[1]);
        return t;
    }
}