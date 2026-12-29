import java.util.*;

public class Main {
    static int r, c, n, t, idx;
    static int[] dx= {0, -1, 1, 0, 0};
    static int[] dy= {0, 0, 0, -1, 1};
    static int[][] board;

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        r=sc.nextInt();
        c=sc.nextInt();
        n=sc.nextInt();
        t=1;
        idx=1;

        board=new int[r][c];
        sc.nextLine();
        for(int i=0; i<r; i++) {
            String str=sc.nextLine();
            for(int j=0; j<c; j++) {
                if(str.charAt(j)=='.') board[i][j]=0;
                else {
                    board[i][j]=idx;
                }
            }
        }
        idx++;

        while(t<=n) {
            if(t>1) {
                if(t%2==0) appendBomb();
                else explode();
            }
            t++;
        }

        for(int i=0; i<r; i++) {
            String str="";
            for(int j=0; j<c; j++) {
                if(board[i][j]==0) str+=".";
                else str+="O";
            }
            System.out.println(str);
        }
    }

    static void appendBomb() {
        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(board[i][j]==0) {
                    board[i][j]=idx;
                }
            }
        }
        idx++;
    }

    static void explode() {
        int[][] tmp=new int[r][c];

        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(board[i][j]==idx-2) {
                    for(int d=0; d<=4; d++) {
                        int nx=i+dx[d];
                        int ny=j+dy[d];

                        if(nx>=0 && nx<r && ny>=0 && ny<c)
                            tmp[nx][ny]=-1;
                    }
                }
            }
        }

        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(tmp[i][j]==-1) board[i][j]=0;
            }
        }
    }
}