package CarRace;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Play {
    private final TryCount tryCount;
    private final List<Car> cars;

    // 이 생성자가 없어서 발생한 에러입니다.
    public Play(TryCount tryCount, List<Car> cars) {
        this.tryCount = tryCount;
        this.cars = cars;
    }

    // 이후 게임 진행 로직
    public void startRace() {
        // this.cars 리스트를 돌면서 전진 로직 수행

        // this.tryCount 횟수만큼 반복
        for(int j=0; j<tryCount.count; j++){
            for(int i=0; i<cars.size();i++){
                for(Car car: cars){
                    if(Run()){
                        car.move();
                    }
                }
            }
        }
    }
    public boolean Run(){
        Random rand = new Random();
        int random = rand.nextInt(10);
        if(random >4){
            return true;
        }
        return false;
    }

}
