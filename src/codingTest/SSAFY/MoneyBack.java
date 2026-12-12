package codingTest.SSAFY;
import java.util.*;
import  java.io.*;
public class MoneyBack {
    public static void main(String[] args) throws IOException{
        int[] money = {50000,10000,5000,1000,500,100,50,10};
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());

        int T  = Integer.parseInt(st.nextToken());
        for(int i =1; i <=T;  i++){
            System.out.println("#"+i);
            int count =0;
            st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            for(int coin: money){
                count = N/ coin;
                N %= coin;
                System.out.print(count + " ");

            }
            System.out.println();
        }
    }
}
