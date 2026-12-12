package codingTest.SSAFY;
import java.util.*;
import java.io.*;
public class HourPlusBack {
    public static void main(String[] args) throws IOException{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int i =1; i<=T; i++){
            st = new StringTokenizer(bf.readLine());
            int oneHour = Integer.parseInt(st.nextToken());
            int oneMinute = Integer.parseInt(st.nextToken());
            int twoHour = Integer.parseInt(st.nextToken());
            int twoMinute = Integer.parseInt(st.nextToken());

            int totalHour = oneHour + twoHour;
            int totalMinute = oneMinute + twoMinute;
            if(totalMinute >= 60){
                while(totalMinute >=60){
                    totalHour += totalMinute/60;
                    totalMinute %= 60;
                }
            }
            if(totalHour > 12){
                totalHour = (totalHour -1)% 12 +1 ;
            }
            System.out.println("#"+ i+" "+ totalHour+" "+totalMinute);

        }
    }
}
