package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Choi {
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case = 1; test_case<=T; test_case++){
            int[] cnt = new int[101];

            st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(bf.readLine());

            while (st.hasMoreTokens()){
                int num = Integer.parseInt(st.nextToken());
                cnt[num]++;
            }
            int maxCount = 0;
            int maxScore = 0;
            for(int score = 0; score < 101; score++){
                int count = cnt[score];
                if(count >= maxCount ){
                    maxCount = count;
                    maxScore = score;
                    // 최빈수가 높으면 최빈수를 초기화, 그리고 최빈수가 같으면서 더 높은 점수을  출력
                }

            }
            System.out.println("#"+test_case+" " + maxScore);

        }
    }
}
