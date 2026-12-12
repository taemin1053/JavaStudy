package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class StringBarBack {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st =new StringTokenizer(bf.readLine());
            String str = st.nextToken();
            int count =1;
            for(int i =0; i< str.length(); i++){
                String str1 = str.substring(0,count);
                String str2 = str.substring(count, count+ count);
                if(str1.equals(str2)){
                    break;
                }
                count++;
            }
            System.out.println("#" + test_case+" " +count);



        }
    }
}
