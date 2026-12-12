package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.IOException;
public class StringBar {
    public static void main(String[] args) throws IOException{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int test_case =1; test_case <=T; test_case++){
            st =new StringTokenizer(bf.readLine());
            String str = st.nextToken();
            int count =1;


            while(true){
                String  str1 = str.substring(0, count );
                String  str2 = str.substring(count, (count)+count);
                if(str1.equals(str2)){
                    break;
                }
                count++;
            }
            System.out.println("#" + test_case + " " +count);

        }

    }
}
