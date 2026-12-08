import java.util.*;

class Solution {
    public String solution(String number, int k) {
        char[] arr=new char[number.length()];
        int idx=0;
        int cnt=k;

        for(char c : number.toCharArray()){
            while(cnt>0 && idx>0 && arr[idx-1]<c){
                idx--;
                cnt--;
            }

            arr[idx++]=c;
        }

        idx-=cnt;

        return new String(arr, 0, idx);
    }
}