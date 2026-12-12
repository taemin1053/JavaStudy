package codingTest;


import java.util.*;
import java.util.regex.Pattern;
class FlowController{


    private int sum(String[] list){
        int sum = 0;
        for(String num : list){
            try{
                int number = Integer.parseInt(num);
                if( number < 0){
                    throw new IllegalArgumentException("잘못된 입력입니다.");
                }
                sum += number;
            } catch (NumberFormatException e){
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

        }
        return sum;
    }

    public int calculator(String number) {
        NumberSplitter splitter =new NumberSplitter(number);
        if (splitter.isGap()) {
            return 0;
        }
        else{
            return sum(splitter.numberSplit());
        }
    }

}
class NumberSplitter{
    private final String number;
    public NumberSplitter(String number){
        this.number = number;
    }
    public boolean isGap(){
        return number.isEmpty();
    }
    private String[] customInput(){
        int endIndex = number.indexOf("\\n");
        if(endIndex == -1){
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        String customCommand = number.substring(2, endIndex);
        if(customCommand.isEmpty()){
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        String[] list = number.substring(endIndex + 2).split(",|:"+"|"+ Pattern.quote(customCommand));

        return list;
    }
    private String[] commonInput(){
        String[] list =  number.split(":|,");
        return list;
    }
    public String[] numberSplit(){

        if(number.startsWith("//")){
            return customInput();
        }
        else {
            return commonInput();
        }
    }

}

public class FreeCourse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String number = sc.nextLine();
        FlowController controller =new FlowController();
        System.out.println(controller.calculator(number));

    }
}
