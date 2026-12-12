package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.IOException;
public class NumberSpinBack2 {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            System.out.println("#"+test_case);
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int row =0; row < N; row++){
                st = new StringTokenizer(bf.readLine());
                for(int col =0; col< N; col++){
                    arr[row][col] = Integer.parseInt(st.nextToken());
                }
            }
            Rocate rocate =new Rocate();
            int[][] r90 = rocate.rocate(arr,N);
            int[][] r180 = rocate.rocate(r90,N);
            int[][] r270 = rocate.rocate(r180,N);

            for(int row =0; row < N; row++){
                for(int col=0; col < N;col++ ){
                    System.out.print(r90[row][col]);
                }
                System.out.print(" ");
                for(int col=0; col < N;col++ ){
                    System.out.print(r180[row][col]);

                }
                System.out.print(" ");
                for(int col=0; col < N;col++ ){
                    System.out.print(r270[row][col]);
                }
                System.out.println();
            }
        }
    }
}
class Rocate {
    public int[][] rocate(int[][] arr, int N){
        int[][] r = new int[N][N];
        for(int i =0; i < N; i++){
            for(int j=0; j <N; j++){
                r[j][N-i-1] =arr[i][j];
            }
        }
        return r;
    }

}
