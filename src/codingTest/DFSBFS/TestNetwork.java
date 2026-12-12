package codingTest.DFSBFS;

import javax.print.attribute.standard.JobKOctets;
import java.util.SortedMap;

public class TestNetwork {
    public int solution(int n, int[][] computers) {
        int answer = 0;
        boolean[] visited = new boolean[n];

        for(int i =0; i < n; i++){
            if(!visited[i]){
                answer++;
                dfs(i,visited,computers,n);
            }
        }
        return answer;
    }
    private void dfs(int current, boolean[] visited, int[][] computer, int n){
        visited[current] = true;
       // System.out.println("visited: " +current+" "+visited[current]);


        for(int next = 0; next < n; next++){
            if(computer[current][next] ==1 && !visited[next]){
                dfs(next,visited,computer,n);
            }

        }
    }

    public static void main(String[] args) {
        int[][] com = {{1,1,0},{1,1,0},{0,0,1}};
        int n = 3;
        TestNetwork network = new TestNetwork();
        System.out.println(network.solution(n,com));
    }
}
