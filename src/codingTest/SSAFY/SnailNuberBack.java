package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SnailNuberBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int[] dx = {0,1,0,-1}; //상하
        int[] dy = {1,0,-1,0};// 좌우
        //동남서북(시계방향)으로 설계
        int T = Integer.parseInt(st.nextToken());
        for(int test_case = 1; test_case <= T; test_case++){
            System.out.println("#" + test_case);
            st =new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int[][] map = new int[N][N];
            int x = 0;
            int y = 0;
            int dir = 0;
            for(int i =0; i < N*N; i++){
                map[x][y] = i+1;
                int nx = x + dx[dir];
                int ny = y + dy[dir];
                if(nx< 0 || ny <0 || nx >= N|| ny >=N || map[nx][ny] !=0){
                    dir = (dir +1) % 4;
                    nx = x + dx[dir];
                    ny = y + dy[dir];
                }
                x = nx;
                y = ny;
            }
            for(int i =0; i< N; i++){
                for(int j =0; j<N; j++){
                    System.out.print(map[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}
