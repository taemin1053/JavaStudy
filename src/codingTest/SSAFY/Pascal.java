package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Pascal {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int test_case=1; test_case <=T; test_case++){
            System.out.println("#"+test_case);
            st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[][] arr = new int[N][N];
            for(int i = 0; i < N; i++){
                for(int j = 0; j <=i; j++){
                    if(j ==0 || j == i){
                        arr[i][j] =1;
                    }
                    else {
                        arr[i][j] = arr[i-1][j-1]+arr[i-1][j];
                    }
                    System.out.print(arr[i][j]+" ");

                }
                System.out.println();
            }
        }
    }
}
