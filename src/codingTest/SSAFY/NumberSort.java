package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import java.util.Arrays;
import java.util.StringTokenizer;

public class NumberSort {
    //T는 테스트 개수, 각 테스트 케이스의 첫번줄에 N이 주어지고 N 개의 숫자가 나옴
    //5이상 50미만이라 Scanner을 사용해도 되지만, BufferedReader, StringTokenizer 연습

    public static void main (String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());

        for(int test_case =1; test_case <= T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int count = Integer.parseInt(st.nextToken());
            int[] arr = new int[count];
            st =new StringTokenizer(bf.readLine());
            for(int i = 0; i<count; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(arr);
            System.out.print("#"+test_case+" ");
            for(int num: arr){
                System.out.print(num+" ");
            }
            System.out.println("");
        }
    }
}
