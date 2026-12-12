package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MaxBInnumberBack {
    public static void main(String[] args) throws IOException {

        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            int[] count = new int[101];
            st= new StringTokenizer(bf.readLine());
            int num =Integer.parseInt(st.nextToken());
            st = new StringTokenizer(bf.readLine());
            while(st.hasMoreTokens()){
                int number = Integer.parseInt(st.nextToken());
                count[number]++;
            }
            int maxValue =0 , maxCount =0;
            for(int i =0; i< count.length; i++){
                if(count[i] >=maxCount){
                    maxValue =i;
                    maxCount = count[i];
                }
            }
            System.out.println("#"+num+" " + maxValue);
        }
    }
}
