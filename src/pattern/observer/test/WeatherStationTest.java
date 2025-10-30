package pattern.observer.test;

import pattern.observer.impl.CurrentConditionDisplay;
import pattern.observer.impl.WeatherDataSubject;

public class WeatherStationTest {

	public static void main(String[] args) {
		WeatherDataSubject subject = new WeatherDataSubject();
		
		CurrentConditionDisplay currentDisplay = new CurrentConditionDisplay(subject);
		
		subject.setMeasurements(80, 65, 30.4f); // Subject 구현체의 상태를 변화시키는 메소드
		currentDisplay.displayField();
		
		subject.setMeasurements(75, 90, 30.4f);
		currentDisplay.displayField(); // 해당 Subject를 구독중인 옵저버 객체의 상태를 테스트 하기위한 코드
	}
}
