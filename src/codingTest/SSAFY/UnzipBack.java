package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class UnzipBack {
    public static void main(String[] args) throws IOException{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int i =1; i <=T; i++){
            System.out.println("#"+i);
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int count =0;
            for(int j =0; j < N; j++){
                st = new StringTokenizer(bf.readLine());
                String ch = st.nextToken();
                int num = Integer.parseInt(st.nextToken());

                while(num >0){
                    if(count == 10){
                        System.out.println();
                        count =0;
                    }
                    System.out.print(ch);
                    num--;
                    count++;
                }
            }
            System.out.println();
        }
    }
}
