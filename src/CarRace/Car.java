package CarRace;

public class Car{
    private final String name;
    private int position = 0;
    public Car(String name){
        validate(name);
        this.name = name;
    }
    public void move(){
        this.position++;
    }
    public int getPosition(int position){
        return position;
    }
    private void validate(String name){
            validateBlank(name);
            validateLength(name);
            validateFormat(name);
    }
    private void validateBlank(String name){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("이름이 비어있습니다.");
        }
    }
    private void validateLength(String name){
        if(name.length() >=5){
            throw new IllegalArgumentException("이름 길이는 5 미만이여야합니다.");
        }
    }
    private void validateFormat(String name){
        if(name.matches(".*[^a-zA-Z0-9가-힣\\s].*")){
            throw new IllegalArgumentException("이름의 특수문제는 들어 갈 수 없습니다.");
        }
    }
}

