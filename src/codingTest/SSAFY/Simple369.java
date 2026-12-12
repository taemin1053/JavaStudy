package codingTest.SSAFY;
import  java.util.*;
import  java.io.*;

public class Simple369 {
    public static void main(String[] args) throws IOException{
        //3,6,9가 나오면 -로해야한다 우선 1-N까지 시작 %10 반복해서 쪼개기 해야할듯
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int N = Integer.parseInt(st.nextToken());
        for(int i=1; i<=N; i++){
            int count = 0;
            int num =i;
            while (num > 0){
                if(num % 10 == 3 || num %10 ==6 || num %10 == 9){
                    count++;
                }
                num = num /10;
            }
            if(count > 0){
                for(int j =0; j < count; j ++){
                    System.out.print("-");

                }
                System.out.print(" ");
            }
            else {
                System.out.print(i+" ");
            }
        }

    }
}
