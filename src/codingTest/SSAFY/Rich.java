package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Rich {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());

        for(int test_case=1; test_case <=T; test_case++){
            st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[] money = new int[N];
            int maxMoney = 0;
            st = new StringTokenizer(bf.readLine());
            for(int i =0; i < N; i++){
                money[i] = Integer.parseInt(st.nextToken());

            }
            //살 수 있는 날은 N-1
            long sum = 0;

            for(int i =N-1; i >= 0; i--){

                if(money[i] > maxMoney){
                    maxMoney = money[i];
                }
                else{
                    sum += (maxMoney - money[i]);
                }

            }
            System.out.println("#"+ test_case+" " + sum);

        }
    }
}
