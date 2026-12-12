package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PasCalBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T =Integer.parseInt(st.nextToken());

        for(int test_case=1; test_case <=T; test_case++){
            System.out.println("#"+test_case);
            st = new StringTokenizer(bf.readLine());
            int N =Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int row = 0; row <N; row++){

                for(int col = 0; col <= row; col++){
                    if(col ==0 || col ==row){
                        arr[row][col] =1;
                    }
                    else{
                        arr[row][col] = arr[row-1][col-1] + arr[row-1][col];
                    }
                    System.out.print(arr[row][col]+" ");
                }
                System.out.println();
            }
        }
    }
}
