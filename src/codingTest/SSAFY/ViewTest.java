package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ViewTest {
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));


        for(int test_case = 1; test_case <=10; test_case++){
            StringTokenizer st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[] arr = new int[N];
            st = new StringTokenizer(bf.readLine());
            for(int i =0; i < N; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            long sum =0;
            for(int i =2; i <N-2; i++){
                int rightMaxValue = Math.max(arr[i+1], arr[i+2]);
                int leftMaxValue = Math.max(arr[i-1], arr[i-2]);
                int totalMaxValue = Math.max(rightMaxValue,leftMaxValue);
                if(arr[i]>totalMaxValue){
                    sum += arr[i]-totalMaxValue;
                }
            }
            System.out.println("#"+ test_case+" "+sum);
        }

    }
}
