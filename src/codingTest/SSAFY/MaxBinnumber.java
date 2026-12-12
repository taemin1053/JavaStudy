package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Scanner;
import java.util.StringTokenizer;

public class MaxBinnumber {
    public static void main(String[] args) throws IOException {
        long start = System.currentTimeMillis();
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T =  Integer.parseInt(st.nextToken());//테스트케이스 수
        //숫자들 사이에서 가장 많이 나온수를 출력해야함 , 만약 수가 같으면 높은 수를 출력
        //테스트 번호를 입력하고, 숫자들을 입력함
        //해쉬맵을 사용해야할 거 같음

        for(int test_case =0; test_case <T; test_case++){
            HashMap<Integer,Integer> hashMap = new HashMap<>();
            st =new StringTokenizer(bf.readLine());
            int testNumber = Integer.parseInt(st.nextToken()); //테스트 번호
            //숫자들 받고 hashMap에 넣기
            //최대값 maxKey, 최대빈도 maxBin
            int maxKey = 0, maxCount = 1;

            st = new StringTokenizer(bf.readLine());
            while(st.hasMoreTokens()) {
                int number = Integer.parseInt(st.nextToken());
                int count = hashMap.getOrDefault(number,0)+1;
                hashMap.put(number, count);
                if(count > maxCount || (maxCount == count && number>maxKey)){
                    maxKey = number;
                    maxCount = count;
                }
            }

            System.out.println("#"+testNumber+" " +maxKey);



        }
        long end = System.currentTimeMillis();     // main 맨 끝
        System.out.println("걸린 시간: " + (end - start) + "ms");
    }
}
