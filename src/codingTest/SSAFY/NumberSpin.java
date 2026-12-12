package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class NumberSpin {
    public static int[][] Rotate(int[][] a, int N){
        int[][] r = new int[N][N];
        for(int i = 0; i < N; i++){
            for(int j=0; j<N; j++){
                r[j][N - i - 1] = a[i][j];
            }
        }
        return r;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <= T; test_case++){
            System.out.println("#"+test_case);
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int row= 0; row < N; row++){
                st = new StringTokenizer(bf.readLine());
                for(int col =0; col < N; col++){
                    arr[row][col] = Integer.parseInt(st.nextToken());
                }
            }
            int[][] r90 = Rotate(arr,N);
            int[][] r180 = Rotate(r90,N);
            int[][] r270 = Rotate(r180,N);
            for(int j =0; j <N; j++) {
                for (int i = 0; i < N; i++) {
                    System.out.print(r90[j][i]);
                }
                System.out.print(" ");
                for (int i = 0; i < N; i++) {
                    System.out.print(r180[j][i]);
                }
                System.out.print(" ");
                for (int i = 0; i < N; i++) {
                    System.out.print(r270[j][i]);
                }
                System.out.println();
            }

        }
    }
}
