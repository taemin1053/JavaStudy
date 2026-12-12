package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.IOException;

public class Unzip {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <= T; test_case++) {
            System.out.println("#"+test_case);
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int count =0;
            for(int i=0; i<N; i++){
                st =new StringTokenizer(bf.readLine());
                String word = st.nextToken();

                int num = Integer.parseInt(st.nextToken());

                for(int j = 0; j< num; j++){
                    if(count ==10){
                        System.out.println("");
                        count =0;
                    }
                    System.out.print(word);
                    count++;
                }
            }
            System.out.println("");
        }

    }
}
