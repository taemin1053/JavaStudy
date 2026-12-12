package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class flyKill {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int row = 0; row <N; row++){
                st= new StringTokenizer(bf.readLine());
                for(int col=0; col < N; col ++){
                    arr[row][col] = Integer.parseInt(st.nextToken());
                }
            }
            int maxKill = 0;
            int sum =0;
            // n = 5, M= 2 일때 i가 0이면, j는 0-1, i가 1이면 j= 1-2 시작위치는 무조건 i임
                //위치
                for(int currRow =0; currRow < N - M+1; currRow++){
                    for(int currCol = 0; currCol < N-M+1; currCol++){
                        //합
                        for(int i =0; i <M; i++){
                            for(int j =0; j< M; j++){
                                sum += arr[currRow+i][currCol+ j];
                            }
                        }
                        maxKill = Math.max(sum,maxKill);
                        sum = 0;
                    }
                }
            System.out.println("#"+ test_case +" " + maxKill);


        }
    }
}
