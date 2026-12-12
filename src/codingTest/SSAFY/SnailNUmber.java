package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SnailNUmber {
    //시계방향으로 숫자가 채워짐 dx,dy를 선언하고, 좌우위아래를 미리 선언하기?
    public static void main(String[] args) throws IOException {
        int[] dr ={0,1,0,-1};//상하
        int[] dc = {1,0,-1,0};//좌우
        //동남서북
        //어차피 크기는 N임 사실상 배열은 N*N을 만들고 우로 N-1만큼 갔을 때 하를 하면된다.
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case = 1; test_case <=T; test_case++){
            System.out.println("#"+test_case);
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[][] map = new int[N][N];
            int r = 0;
            int c =0;
            int nr= 0;
            int nc =0;
            int dir =0;

            for(int i =0; i<N*N; i++){
                map[r][c] = i +1;
                nr = r + dr[dir];
                nc = c + dc[dir];
                if(nr< 0 ||nc <0 || nr >=N || nc >=N || map[nr][nc] != 0){
                    dir = (dir+1)%4;
                    nr = r + dr[dir];
                    nc = c + dc[dir];
                }
                r =nr;
                c =nc;


            }
            for(int i = 0; i < N; i++){
                for(int j =0; j <N; j++){
                    System.out.print(map[i][j]+" ");
                    if(j==N-1){
                        System.out.println();
                    }
                }
            }
        }

    }

}
