import java.util.*;

public class Main {
    static int n, m;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        m=sc.nextInt();

        long[] arr=new long[n+1];
        int sum=0;
        for(int i=1; i<=n; i++){
            arr[i]=arr[i-1]+sc.nextInt();
        }

        Map<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<=n; i++){
            int num=(int)(arr[i]%m);
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        System.out.println(calc(map));
    }

    static long calc(Map<Integer, Integer> map){
        long sum=0;
        for(int key : map.keySet()){
            long num=map.get(key);
            sum+=num*(num-1)/2;
        }
        return sum;
    }
}