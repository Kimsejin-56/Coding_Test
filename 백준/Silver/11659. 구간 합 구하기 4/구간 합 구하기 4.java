import java.util.*;

public class Main {
    static int n, m;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        m=sc.nextInt();

        int[] arr=new int[n];
        int[] sum=new int[n+1];
        int num=0;
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            num+=arr[i];
            sum[i+1]+=num;
        }

        for(int i=0; i<m; i++){
            int start=sc.nextInt();
            int end=sc.nextInt();

            System.out.println(sum[end]-sum[start-1]);
        }
    }
}

