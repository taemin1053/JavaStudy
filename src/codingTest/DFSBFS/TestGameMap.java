package codingTest.DFSBFS;

import java.util.LinkedList;
import java.util.Queue;

class MinDistance {
    private static final int[] dx = {-1,1,0,0};
    private static final int[] dy = {0,0,-1,1};

    private static class Node {
        int x, y, distance;
        public Node(int x, int y, int distance){
            this.distance = distance;
            this.x = x;
            this.y = y;
        }
    }
    public int bfs(int[][] map){
        int n = map.length;;
        int m = map[0].length;
        boolean[][] visited = new boolean[n][m];

        Queue<Node> queue =new LinkedList<>();

        queue.offer(new Node(0,0,1));
        visited[0][0] =true;

        while(!queue.isEmpty()){
            Node current = queue.poll();

            if(current.x == n-1 && current.y == m-1){
                return current.distance;
            }
            for(int i = 0; i < 4;i++ ){
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                if(nx >= 0 && ny >= 0 && nx < n && ny < m ){
                    if(map[nx][ny] == 1 && !visited[nx][ny]){
                        visited[nx][ny] = true;
                        queue.offer(new Node(nx,ny, current.distance+1));
                    }
                }
            }
        }
        return -1;
    }
}
public class TestGameMap {
    public int solution(int[][] maps) {
        MinDistance minDistance = new MinDistance();
        return minDistance.bfs(maps);
    }

    public static void main(String[] args) {
        TestGameMap gameMap =new TestGameMap();
        int[][] map = {{1,0,1,1,1},{1,0,1,0,1},{1,0,1,1,1},{1,1,1,0,1},{0,0,0,0,1}};
        System.out.println(gameMap.solution(map));
    }
}
