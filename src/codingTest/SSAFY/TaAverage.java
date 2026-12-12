package codingTest.SSAFY;

import java.io.*;
import java.util.*;
public class TaAverage {
    //조교의 숫자 매기기
    //학점은 상대 평가
    //중간 35, 기말 45, 과제 20
    //10 개의 평점을 총점이 높은 순서 부여 하지만 각각의 평점은 같은 비율로 부여 가능
    //N명 , N은 10의 배수 ,K번째 인덱스 ,테스트 케이스 T, K번째 입력값이 같은 얘는 존재하지 않는다
    public static void main(String[] args) throws IOException{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        //테스트 케이스 개수
        int T = Integer.parseInt(st.nextToken());
        //테스트 시작 반복문
        for(int test_case =1; test_case <= T; test_case++){
            //학생 점수들 넣기
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            // 타겟인덱스 저장
            int targetIndex = Integer.parseInt(st.nextToken());
            //저장할 배열 생성
            Double[] numberArr = new Double[N];
            for(int i = 0; i < N; i++){
                st = new StringTokenizer(bf.readLine());
                int middleTest = Integer.parseInt(st.nextToken());
                int finalTest  = Integer.parseInt(st.nextToken());
                int subjectTest = Integer.parseInt(st.nextToken());
                double sum = (middleTest * 0.35) + (finalTest * 0.45) + (subjectTest * 0.20);
                numberArr[i] = sum;
            }
            //targetIndex 점수 저장하기
            double targetScore = numberArr[targetIndex -1];
            //배열 sort하기
            Arrays.sort(numberArr, Collections.reverseOrder());
            //등급 배열 정의
            String[] rank = {"A+","A0","A-","B+","B0","B-","C+","C0","C-","D0"};
            //타켓 인덱스 -> 타켓 점수 -> 정렬된 배열에서 몇번째인지 확인하기
            int target = 0;
            for(int j =0; j< numberArr.length; j++){
                if(numberArr[j] == targetScore){
                    target = j;
                    break;
                }
            }
            //식 대입 rank[target / (N/10)]
            int Service = target/(N/10);
            String answer = rank[Service];
            System.out.println("#"+test_case+" " + answer);
        }
    }
}
