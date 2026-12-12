package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PuzzleBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <= T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int totalCOunt =0;
            int[][] arr =new int[N][N];
            for(int i=0; i<N; i++){
                st = new StringTokenizer(bf.readLine());
                for(int j=0; j <N; j++){
                    arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            for(int i = 0; i <N; i++){
                int Colcount =0;
                int Rowcount = 0;
                for(int j=0; j<N; j++){
                    if(arr[i][j] == 1){
                        Colcount++;
                    }
                    else {
                        if(Colcount ==K){
                            totalCOunt++;
                        }
                        Colcount =0;
                    }
                    if(Colcount ==K){
                        totalCOunt++;
                    }
                    if(Rowcount ==K){
                        totalCOunt++;
                    }

                }
            }
        }

    }
}
