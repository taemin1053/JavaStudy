package codingTest.SSAFY;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Average{
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        //maxNumber=0, minNumber=100000 으로 설정하고 하는 방법도 있긴함 if문 써서
        int T =Integer.parseInt(st.nextToken());
        for(int test_case = 1; test_case <= T; test_case++){
            int[] arr = new int[10];
            double sum =0;
            st = new StringTokenizer(bf.readLine());
            for(int i =0; i <10; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(arr);
            for(int i = 1; i<9; i++){
                sum += arr[i];
            }
            long avg = Math.round(sum/8);
            System.out.println("#"+test_case+" " + avg);
        }
    }
}