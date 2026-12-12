package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Puzzle {
    public static void main(String[] args) throws IOException {
        //딱 맞게 들어가야하나봄
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());

        int T =Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st= new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int[][] arr= new int[N][N];
            int totalCount =0;
            for(int i =0; i<N; i++){
                st = new StringTokenizer(bf.readLine());

                for(int j =0; j < N; j++){
                    arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            for(int i =0; i<N; i++){
                int Rowcount =0;
                int ColCount =0;
                for(int j =0; j <N; j++){
                    //가로 k길이 찾기,

                    if(arr[i][j] == 1){
                        Rowcount++;
                    }
                    else {
                        if(Rowcount == K){
                            totalCount++;
                        }
                        Rowcount =0;

                    }

                    if(arr[j][i] ==1){
                        ColCount++;
                    }
                    else{
                        if(ColCount ==K){
                            totalCount++;

                        }
                        ColCount=0;
                    }
                }
                if (Rowcount == K) totalCount++;
                if (ColCount == K) totalCount++;
            }
            System.out.println("#"+test_case+" "+ totalCount);
        }
    }
}
