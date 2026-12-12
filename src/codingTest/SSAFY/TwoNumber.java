package codingTest.SSAFY;
import  java.util.*;
import java.io.*;

public class TwoNumber {
        public static void main(String[] args) throws IOException {
            BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(bf.readLine());
            int T = Integer.parseInt(st.nextToken());
            for (int test_case = 1; test_case <= T; test_case++) {
                st = new StringTokenizer(bf.readLine());
                int N = Integer.parseInt(st.nextToken());
                int M = Integer.parseInt(st.nextToken());

                int[] nNumber = new int[N];
                int[] mNumber = new int[M];

                // 1. 입력은 원래 길이대로 먼저 다 읽는다
                st = new StringTokenizer(bf.readLine());
                for (int i = 0; i < N; i++) {
                    nNumber[i] = Integer.parseInt(st.nextToken());
                }
                st = new StringTokenizer(bf.readLine());
                for (int j = 0; j < M; j++) {
                    mNumber[j] = Integer.parseInt(st.nextToken());
                }

                // 2. 다 읽은 뒤, N이 더 길면 배열과 길이를 같이 바꾼다
                if (N > M) {
                    int[] tempArr = nNumber;
                    nNumber = mNumber;
                    mNumber = tempArr;

                    int tempLen = N;
                    N = M;
                    M = tempLen;
                }

                // 3. 이제 nNumber가 항상 짧은 쪽
                int maxValue = Integer.MIN_VALUE;
                for (int i = 0; i < M - N + 1; i++) {
                    int sum = 0;
                    for (int j = 0; j < N; j++) {
                        sum += nNumber[j] * mNumber[i + j];
                    }
                    if (sum > maxValue) {
                        maxValue = sum;
                    }
                }
                System.out.println("#" + test_case + " " + maxValue);
            }
        }

}
