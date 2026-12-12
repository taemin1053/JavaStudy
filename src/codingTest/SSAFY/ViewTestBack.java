package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ViewTestBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        for(int test_case =1; test_case <=10; test_case++){
            StringTokenizer st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[] arr = new int[N];
            st =new StringTokenizer(bf.readLine());
            for(int i = 0; i < N; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            int sum =0;
            for(int j =2; j < N-2; j++){
                int Rmax = Math.max(arr[j+1], arr[j+2]);
                int Lmax = Math.max(arr[j-1],arr[j-2]);
                int totalMax = Math.max(Rmax,Lmax);
                if(arr[j]>totalMax){
                    sum+= arr[j] - totalMax;
                }
            }
            System.out.println("#"+ test_case+" "+ sum);
        }
    }
}
