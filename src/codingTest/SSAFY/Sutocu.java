package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Sutocu {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T =Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++) {
            int[][] arr = new int[9][9];
            boolean[] check = new boolean[10];
            int isTrue = 1;
            //배열 넣기
            for (int row = 0; row < 9; row++) {
                st = new StringTokenizer(bf.readLine());
                for (int col = 0; col < 9; col++) {
                    arr[row][col] = Integer.parseInt(st.nextToken());
                }
            }
            //int sum = 0;
            for(int r =0; r < 9; r +=3){
                for(int c =0; c <9; c+=3){
                    Arrays.fill(check,false);
                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            int num = arr[r+i][c+j];
                            if (check[num]) {
                                isTrue = 0;
                                break;
                            }
                            check[num] = true;
                            /*
                            if (sum > 45) {
                                isTrue = 0;
                                break;
                            }
                            sum += arr[i][j]; */
                        }
                    }
                }
            }

            if (isTrue == 1) {

                //sum = 0;
                for(int col =0; col< 9; col++) {
                    Arrays.fill(check, false);
                    for (int row = 0; row < 9; row++) {
                        int num = arr[row][col];
                        if (check[num]) {
                            isTrue = 0;
                            break;
                        }
                        check[num] = true;
                        /*if (sum > 45) {
                            isTrue = 0;
                            break;
                        }
                        sum += arr[row][col]; */
                    }
                }
            }
            if (isTrue == 1) {
                //sum = 0;

                for(int row =0; row <9; row++) {
                    Arrays.fill(check, false);
                    for (int col = 0; col < 9; col++) {
                        int num = arr[row][col];
                        if (check[num]) {
                            isTrue = 0;
                            break;
                        }
                        check[num] = true;
                       /* if (sum > 45) {
                            isTrue = 0;
                            break;
                        }
                        sum += arr[row][col];*/

                    }
                }
            }
            System.out.println("#" + test_case + " " + isTrue);
        }
    }
}
