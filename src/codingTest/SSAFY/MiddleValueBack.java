package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class MiddleValueBack {
    public static void main(String[] args) throws IOException {

        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int sum =0;
            ArrayList<Integer> number = new ArrayList<>();
            for(int i =0; i < 10; i++){
                int num = Integer.parseInt(st.nextToken());
                number.add(num);
                sum += num;

            }
            Collections.sort(number);
            long mid = Math.round((sum - (number.get(0)+ number.get(9)))/8.0);
            System.out.println("#"+ test_case+" "+ mid);



        }
    }
}
