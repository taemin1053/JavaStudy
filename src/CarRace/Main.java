package CarRace;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Car> carList = new ArrayList<>();
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.next();
        String[] nameList = name.split(",");
        for(String names : nameList){
            Car car = new Car(names);
            carList.add(car);
        }
        System.out.println("시도할 횟수는 몇번인가요?");
        String tryCount = scanner.next();
        TryCount count = new TryCount(tryCount);
        Play play =new Play(count, carList);
    }
}
