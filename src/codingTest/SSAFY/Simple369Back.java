package codingTest.SSAFY;
import java.nio.Buffer;
import java.util.*;
import java.io.*;

//하기 싫어도해 할건 해야지 하고 싶은것만 하면 짐승이지 사람이냐

public class Simple369Back {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        //숫자 받기
        int N = Integer.parseInt(st.nextToken());
        for(int i=1; i<=N; i++){
            int count = 0;
            int num =i;
            while(num>0){
               if(num % 10 == 3||num % 10 == 6||num % 10 == 9) {
                   count++;
               }
               num/=10;
            }
            if(count > 0){
                for(int j =0; j <count; j++){
                    System.out.print("-");
                }
                System.out.print(" ");
            }
            else {
                System.out.print(i +" ");
            }

        }



    }
}
