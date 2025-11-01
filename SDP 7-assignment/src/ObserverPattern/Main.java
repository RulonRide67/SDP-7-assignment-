package ObserverPattern;

import ObserverPattern.data.WeatherData;
import ObserverPattern.display.CurrentConditionsDisplay;
import ObserverPattern.display.StatisticsDisplay;

public class Main {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);

        weatherData.setMeasurements(25, 65, 1013);
        weatherData.setMeasurements(27, 70, 1012);
        weatherData.setMeasurements(23, 90, 1014);
    }
}