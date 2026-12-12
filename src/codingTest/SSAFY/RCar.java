package codingTest.SSAFY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class RCar {

    public static void main(String[] args) throws IOException {
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(bf.readLine());
        int T =Integer.parseInt(st.nextToken());

        for(int test_case=1; test_case<=T; test_case++){
            Miter mt = new Miter(0,0);

            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            for(int i=0; i <N; i++){
                st = new StringTokenizer(bf.readLine());
                int command = Integer.parseInt(st.nextToken());
                if(command ==0){
                    mt.plusTotal();
                    continue;
                }
                int commandValue = Integer.parseInt(st.nextToken());
                if(command ==1){
                    mt.plusSpeed(commandValue);
                    mt.plusTotal();
                }
                if(command ==2){
                    mt.minusSpeed(commandValue);
                    mt.plusTotal();
                }
            }
           int total =  mt.getTotal();
            System.out.println("#"+ test_case +" "+ total );
        }
    }
}
class Miter{
    private int total;
    private int speed ;
    public Miter(int total, int speed){
        this.total = total;
        this.speed =speed;
    }
    public void plusSpeed(int plusValue){
        speed += plusValue;
    }

    public void minusSpeed(int minusValue){
        if(minusValue > speed){
            speed =0;

        }
        else {
            speed -= minusValue;
        }
    }
    public void plusTotal(){
        total +=speed;
    }
    public int getTotal(){
        return total;
    }
}
