package codingTest.DFSBFS;


import java.util.LinkedList;
import java.util.Queue;


public class TestWordChange {
    class Node{
        String word;
        int count;

        public Node(String word, int count){
            this.word = word;
            this.count = count;
        }
    }
    public int solution(String begin, String target, String[] words){
        //word속에 타겟이 있는지 확인하기 없으면 0으로 return
        boolean isTarget = false;
        for(String word : words){
            if(word.equals(target)){
                isTarget = true;
                break;
            }
        }
        if(!isTarget){
            return 0;
        }
        return bfs(begin, target, words);
    }
    private int bfs(String begin, String target,String[]words){
        //node를 통한 큐 생성
        Queue<Node> queue = new LinkedList<>();
        boolean[] visited = new boolean[words.length];

        queue.offer(new Node(begin, 0));

        while (!queue.isEmpty()){
            Node current = queue.poll();

            if(current.word.equals( target)){
                return current.count;
            }
            for(int i = 0; i< words.length; i++){

                //만난적 없었고, 한글자만 다른지 체킹
                if(!visited[i] && canConvert(current.word, words[i]) == 1){
                    visited[i] = true;
                    queue.offer(new Node(words[i], current.count+1 ));
                }
            }
        }
        return 0;
    }

    private int canConvert(String word1, String word2){
        int diffCount = 0;
        for(int i=0; i< word1.length(); i++){
            if(word1.charAt(i) !=  word2.charAt(i)){
                diffCount++;
            }
        }
        return diffCount;
    }

}
