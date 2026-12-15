import java.util.*;

class Solution {
    static int answer;
    static boolean pass;

    public int solution(int m, int n, String[] board) {
        answer = 0;
        pass=true;
        char[][] arr=new char[m][n];
        for(int i=0; i<m; i++){
            String str=board[i];
            arr[i]=str.toCharArray();
        }

        while(pass){
            pass=false;
            arr=breakBlock(m, n, arr);
            arr=down(m, n, arr);
        }

        return answer;
    }

    public char[][] down(int m, int n, char[][] arr){
        char[][] tmp=new char[m][n];
        for(char[] c : tmp){
            Arrays.fill(c, '0');
        }

        for(int i=0; i<n; i++){
            Deque<Character> stack=new ArrayDeque<>();
            for(int j=0; j<m; j++){
                if(arr[j][i]=='0') continue;
                stack.push(arr[j][i]);
            }

            for(int j=m-1; j>=0; j--){
                if(stack.isEmpty()) break;

                tmp[j][i]=stack.pop();
            }
        }

        return tmp;
    }

    public char[][] breakBlock(int m, int n, char[][] arr){
        char[][] chars=new char[2][2];
        char[][] copy=new char[m][n];
        for(int i=0; i<m-1; i++){
            for(int j=0; j<n-1; j++){
                if(arr[i][j]=='0') continue;

                for(int x=i; x<i+2; x++){
                    for(int y=j; y<j+2; y++){
                        chars[x-i][y-j]=arr[x][y];
                    }
                }

                char c=chars[0][0];
                int cnt=0;
                for(int x=0; x<2; x++){
                    for(int y=0; y<2; y++){
                        if(c==chars[x][y]) cnt++;
                    }
                }

                if(cnt==4){
                    pass=true;
                    for(int x=i; x<i+2; x++){
                        for(int y=j; y<j+2; y++){
                            copy[x][y]='0';
                        }
                    }
                }
            }
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(copy[i][j]=='0') {
                    arr[i][j]='0';
                    answer++;
                }
            }
        }

        return arr;
    }
}