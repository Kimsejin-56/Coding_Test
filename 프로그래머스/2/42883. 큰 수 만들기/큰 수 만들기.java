import java.util.*;

class Solution {
    public String solution(String number, int k) {
        String answer = "";
        int[] arr=new int[number.length()];
        int idx=0;
        int max=0;
        int cnt=k;
        for(char c : number.toCharArray()){
            arr[idx++]=Integer.parseInt(String.valueOf(c));
        }

        for(int i=0; i<=k; i++){
            max=Math.max(arr[i], max);
        }

        for(int i=0; i<=k; i++){
            if(max!=arr[i]) {
                arr[i]=-1;
                cnt--;
            } else break;
        }

        for(int i=0; i<arr.length-1; i++){
            if(arr[i]==-1) continue;
            if(cnt<=0) break;

            idx=i;
            while (cnt>0 && idx>=0 && arr[idx]<arr[i+1]) {
                if (arr[idx]==-1) {
                    idx--;
                    continue;
                }

                arr[idx]=-1;
                idx--;
                cnt--;
            }
        }

        idx=arr.length-1;
        while(cnt>0){
            arr[idx--]=-1;
            cnt--;
        }

        for(int i : arr){
            if(i==-1) continue;
            answer+=i;
        }

        return answer;
    }
}