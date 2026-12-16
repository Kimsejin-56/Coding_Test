import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;

class Music{
    int start, end;
    String title, melody, sing;

    public Music(int start, int end, String title, String melody){
        this.start=start;
        this.end=end;
        this.title=title;
        this.melody=melody;
    }
}

class Solution {
    public String solution(String m, String[] musicinfos) {
        String answer = "(None)";
        m=convert(m);

        List<Music> music=new ArrayList<>();
        for(String str : musicinfos){
            String[] arr=str.split(",");
            music.add(new Music(getTime(arr[0]), getTime(arr[1]), arr[2], convert(arr[3])));
        }

        for(Music o : music){
            int len=o.melody.length();
            String str="";
            for(int i=0; i<o.end-o.start; i++){
                str+=o.melody.charAt(i%len);
            }
            o.sing=str;
        }
        
        int max=0;
        for(Music o : music){
            int t=o.end-o.start;
            if(o.sing.contains(m) && max<t) {
                max=t;
                answer=o.title;
            }
        }

        return answer;
    }

    public int getTime(String time){
        int t=0;
        String[] arr=time.split(":");
        t=Integer.parseInt(arr[0])*60;
        t+=Integer.parseInt(arr[1]);
        return t;
    }

    public String convert(String s){
        s=s.replace("C#", "c");
        s=s.replace("D#", "d");
        s=s.replace("F#", "f");
        s=s.replace("A#", "a");
        s=s.replace("G#", "g");
        return s;
    }
}