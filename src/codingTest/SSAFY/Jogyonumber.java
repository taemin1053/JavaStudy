package codingTest.SSAFY;
import java.util.*;
import java.io.*;

public class Jogyonumber {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++ ){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            Double[] score = new Double[N];
            for(int i = 0; i < N; i++){
                st = new StringTokenizer(bf.readLine());
                double mid = Integer.parseInt(st.nextToken());
                double last = Integer.parseInt(st.nextToken());
                double sub = Integer.parseInt(st.nextToken());
                score[i] = (mid * 0.35) + (last * 0.45) + (sub * 0.20);
            }
            double targetScore = score[K -1];
            Arrays.sort(score, Collections.reverseOrder());
            int target = 0;
            for(int j =0; j < score.length; j++){
                if(targetScore == score[j]){
                    target = j;
                }
            }

            String[] rank = {"A+","A0","A-","B+","B0","B-","C+","C0","C-","D0"};
            String answer = rank[target / (N/10)];
            System.out.println("#" + test_case +" " + answer);
        }
    }
}
