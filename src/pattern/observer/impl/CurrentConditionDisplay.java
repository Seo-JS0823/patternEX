package pattern.observer.impl;

import pattern.observer.interfaces.DisplayElement;
import pattern.observer.interfaces.Observer;

public class CurrentConditionDisplay implements Observer, DisplayElement {

	private float temprature;
	private float humidity;
	
	@SuppressWarnings("unused")
	private WeatherDataSubject weatherData;
	
	public CurrentConditionDisplay(WeatherDataSubject weatherData) {
		this.weatherData = weatherData;
		weatherData.registerObserver(this);
	}
	
	@Override
	public void display() {
		System.out.println("현재 상태: 온도 " + this.temprature + "F, 습도 " + humidity + "%");
	}

	@Override
	public void update(float temp, float humidity, float pressure) {
		this.temprature = temp;
		this.humidity = humidity;
		display();
	}
	
	public void displayField() {
		System.out.println("CurrentConditionDisplay temprature : " + temprature);
		System.out.println("CurrentConditionDisplay humidity : " + humidity);
	}

}
