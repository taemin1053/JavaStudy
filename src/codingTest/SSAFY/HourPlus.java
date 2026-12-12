package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class HourPlus {
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case<=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int oneHour = Integer.parseInt(st.nextToken());
            int oneMinute = Integer.parseInt(st.nextToken());
            int twoHour = Integer.parseInt(st.nextToken());
            int twoMinute = Integer.parseInt(st.nextToken());
            int totalHour = oneHour + twoHour;
            int totalMinute = oneMinute + twoMinute;
            if(totalMinute >=60){
                int count = totalMinute/60;
                for(int i =0; i<count; i++){
                    totalHour++;
                }
                totalMinute = totalMinute %60;
            }
            if(totalHour >=12){
                totalHour = ((totalHour-1)%12) +1;
            }
            System.out.println("#"+test_case+" "+ totalHour+" "+totalMinute);
        }
    }
}
