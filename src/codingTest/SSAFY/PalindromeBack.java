package codingTest.SSAFY;

import  java.util.*;
import  java.io.*;
public class PalindromeBack {
    public static void main(String[] args) throws IOException{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int T =  Integer.parseInt(st.nextToken());
        for(int i =1; i<=T; i++){
            st = new StringTokenizer(bf.readLine());
            String word = st.nextToken();
            int check = 1;
            int length = word.length();
            for(int j = 0; j < word.length(); j++){
                if(word.charAt(j) != word.charAt(length-j-1)){
                    check = 0;
                    break;
                }
            }
            //StringBuilder sb =new StringBuilder(word);
            //sb.reverse().toString();
            int reversCheck = 0;
            String reverse = new StringBuilder(word).reverse().toString();
            if(reverse.equals(word)){
                reversCheck =1;
            }
            int totalCheck = 0;
            if(check == 1 &&  reversCheck ==1 ){
                totalCheck =1;
            }
            System.out.println("#"+ i + " " + totalCheck);
        }

    }
}
