import java.util.*;

public class Main {
    static int n, k, s, x, y;
    static int[][] board;
    static int[] dx={-1, 0, 1, 0};
    static int[] dy={0, -1, 0, 1};

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        k=sc.nextInt();

        board=new int [n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]=sc.nextInt();
            }
        }

        s=sc.nextInt();
        x=sc.nextInt();
        y=sc.nextInt();
        int t=1;

        while(t<=s){
            spread();
            if(exit()) break;
            t++;
        }

        System.out.println(board[x-1][y-1]);
    }

    static void spread(){
        int[][] tmp=new int[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(board[i][j]>0){
                    for(int d=0; d<4; d++){
                        int nx=i+dx[d];
                        int ny=j+dy[d];

                        if(nx>=0 && ny>=0 && nx<n && ny<n){
                            if(tmp[nx][ny]==0 || tmp[nx][ny]>board[i][j]) tmp[nx][ny]=board[i][j];
                        }
                    }
                }
            }
        }

        for(int i=0; i<n; i++) {
            for (int j = 0; j < n; j++) {
                if(board[i][j]>0) continue;
                if(tmp[i][j]>0) board[i][j]=tmp[i][j];
            }
        }
    }

    static boolean exit(){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++) {
                if(board[i][j]==0) return false;
            }
        }
        return true;
    }
}