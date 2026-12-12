package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class flyKillBack {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());

        for(int test_case =1; test_case <=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int row =0; row < N; row++){
                st = new StringTokenizer(bf.readLine());
                for(int col=0; col<N; col++){
                    arr[row][col] = Integer.parseInt(st.nextToken());
                }
            }
            int sum =0;
            int maxKill = 0;
            //위치반복문
            for(int currRow = 0; currRow < N - M+1; currRow++){
                for(int currCol =0; currCol < N-M+1; currCol++){
                    //합 반복문
                    for(int i =0; i<M; i++){
                        for(int j = 0; j <M; j++){
                            sum += arr[currRow+i][currCol+j];
                        }
                    }
                    maxKill = Math.max(sum, maxKill);
                    sum =0;
                }

            }
            System.out.println("#"+test_case+" "+maxKill);
        }
    }
}
