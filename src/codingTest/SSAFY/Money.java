package codingTest.SSAFY;
import java.util.*;
import java.io.*;
public class Money {
    public static void main(String[] args) throws IOException{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int[] Money = {50000, 10000, 5000, 1000, 500, 100, 50,10};
        int T =Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            System.out.println("#"+ test_case);
            st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            for(int money : Money){
                int count  = N/ money;
                N %= money;
                System.out.print(count+ " ");
            }
            System.out.println();
        }

    }
}
