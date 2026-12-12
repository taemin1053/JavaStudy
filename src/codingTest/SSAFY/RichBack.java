package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class RichBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[] arr = new int[N];
            st = new StringTokenizer(bf.readLine());
            for(int num =0; num < N; num++){
                arr[num] = Integer.parseInt(st.nextToken());
            }
            long sum =0;
            int maxValue = 0;
            for(int i =N-1; i >=0; i--){
                if(arr[i] > maxValue){
                    maxValue = arr[i];
                }
                else{
                    sum += (maxValue - arr[i]);
                }
            }
            System.out.println("#"+ test_case+" "+ sum);

        }
    }
}
