package codingTest.SSAFY;
import java.io.*;
import java.util.*;
public class Calendar {
    public static void main(String[] args) throws IOException{
        int[] calendar = {31,28,31,30,31,30,31,31,30,31,30,31};
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st =new StringTokenizer(bf.readLine());
            int firstMonth = Integer.parseInt(st.nextToken());
            int firstDay = Integer.parseInt(st.nextToken());
            int lastMonth = Integer.parseInt(st.nextToken());
            int lastDay = Integer.parseInt(st.nextToken());
            int fday =0;
            int lday =0;
            for(int i =0; i<firstMonth-1; i++){
                // 3월 5일 부터 4월 5일까지라고 하면 3월은 31일 31-5+1 , 4월에서 5일 ->31-5+1+5
                // 총 정리하면 퍼스트먼스의 총일(calendar[i])- 퍼스트데이 + 1 + 라스트데이일수 인데 반복문이라 현재달만 생각해봐
                //첫달부터 마지막 달을 다 더하고 3월 5일 ~ 6월 10일까지면 걍 1월 1일 기준으로 몇일인지하고 차이 몇일인지 확인하면 되지 않을까?
                 fday += calendar[i];
                 //3월 5이라고 하면 2월까지 다 더하고 5만 더하면 된다
            }
            fday+=firstDay;
            for(int i =0; i< lastMonth-1; i++){
                lday += calendar[i];
            }
            lday += lastDay;
            int sum =lday-fday+1;
            System.out.println("#"+test_case+" "+ sum);
        }


    }
}
