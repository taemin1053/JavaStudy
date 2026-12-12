package codingTest.SSAFY;
import java.io.*;
import java.util.*;
public class CalendarBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());

        for (int i = 1; i <= T; i++) {
            int[] calender = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            st = new StringTokenizer(bf.readLine());
            int oneMouth = Integer.parseInt(st.nextToken());
            int oneDay = Integer.parseInt(st.nextToken());
            int twoMouth = Integer.parseInt(st.nextToken());
            int twoDay = Integer.parseInt(st.nextToken());
            //1월 1일 부터 어느정도까지인지 확인하기
            int oneTotal = 0;
            for (int j = 0; j < oneMouth - 1; j++) {
                oneTotal += calender[j];
            }
            oneTotal += oneDay;
            int twoTotal = 0;
            for (int j = 0; j < twoMouth - 1; j++) {
                twoTotal += calender[j];
            }
            twoTotal += twoDay;
            int total = twoTotal - oneTotal + 1;
            System.out.println("#" + i + " " + total);

        }
    }
}
