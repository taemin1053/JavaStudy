package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
//복습 내용
//char[] wordArr로 옮기는 단계 없이 word.charAt(i)를 바로 써도 돼요. 코드가 더 짧아져요.
//StringBuilder로 new StringBuilder(word).reverse().toString().equals(word) 한 줄로도 풀려요. 다음 복습 때 이 방식으로도 풀어 보면 비교가 돼요.

public class Palindrome {
    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int T = Integer.parseInt(st.nextToken());

        for(int test_case= 1; test_case <=T; test_case++){

            st = new StringTokenizer(bf.readLine());
            String word = st.nextToken();
            int length = word.length();
            char[] wordArr = new char[length];
            boolean test = true;
            for(int j = 0; j< wordArr.length; j++){
                wordArr[j] = word.charAt(j);
            }
                for(int i = 0; i < length/2; i++){
                    //만약 0~5까지라면 길이는 6이고  0,5 ,1,4 , 2,3 i이고 length-i네
                    if(wordArr[i] != wordArr[length-1-i]){
                        test =false;
                    }
                }
                if(test){
                    System.out.println("#"+test_case + " " + "1");
                }
                else {
                    System.out.println("#"+test_case + " " + "0");
                }

        }
    }
}
