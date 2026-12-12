package codingTest.SSAFY;

import java.util.*;
import java.io.*;
public class numberSort2 {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            Integer[] number = new Integer[N];
            st =new StringTokenizer(bf.readLine());
            for(int i = 0; i< number.length; i++){
                number[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(number, Collections.reverseOrder()); //내림차순 Collections.reverseOrder()를 쓸땐 int가 Integer로 해야함
            System.out.print("#"+test_case+" ");
            for(int i =0; i < number.length; i++){
                System.out.print(number[i]+" ");
            }
            System.out.println();
        }
    }
}
