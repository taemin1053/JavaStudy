package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class NumberSpinBack {
    public static class NumbersMethod {
        public static int[][] rocate(int[][] arr, int N){
            int[][] r = new int[N][N];
            for(int i =0; i <N; i++){
                for(int j =0; j <N; j++){
                    r[j][N-i-1] = arr[i][j];
                }
            }
            return r;
        }

    }
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());

        for(int test_case =1; test_case <=T; test_case++){
            st = new StringTokenizer(bf.readLine());
            int N =Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int row =0; row < N; row++){
                st = new StringTokenizer(bf.readLine());
                for(int col = 0; col <N; col++){
                    arr[row][col] = Integer.parseInt(st.nextToken());
                }
            }
            int[][] r90 = NumbersMethod.rocate(arr,N);
            int[][] r180 = NumbersMethod.rocate(r90,N);
            int[][] r270 = NumbersMethod.rocate(r180,N);
            for(int i =0; i<N; i++){
                for(int j =0; j <N; j++){
                    System.out.print(r90[i][j]);
                }
                System.out.print(" ");
                for(int j =0; j <N; j++){
                    System.out.print(r180[i][j]);
                }
                System.out.print(" ");
                for(int j =0; j <N; j++){
                    System.out.print(r270[i][j]);
                }
                System.out.print(" ");
            }

        }

    }
}
