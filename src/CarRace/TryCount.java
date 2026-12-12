package CarRace;

public class TryCount {
    int  count;
    public TryCount(String count){
        validate(count);
        this.count = Integer.parseInt(count);
    }
    private void validate(String count){
        validateMinus(count);
        validateNumber(count);
    }
    private void validateMinus(String count){
        int countInt = Integer.parseInt(count);
        if(countInt <1){
            throw new IllegalArgumentException("0보다 큰 수 를 입력해야합니다.");
        }
    }
    private void validateNumber(String count){
        try{
            int countInt = Integer.parseInt(count);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("숫자를 입력해야합니다.");
        }
    }
}
