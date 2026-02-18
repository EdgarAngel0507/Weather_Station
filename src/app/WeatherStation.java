/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import subject.WeatherData;
import Display.*;

public class WeatherStation {

    public static void main(String[] args) {

        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentDisplay =
                new CurrentConditionsDisplay(weatherData);

        StatisticsDisplay statisticsDisplay =
                new StatisticsDisplay(weatherData);

        ForecastDisplay forecastDisplay =
                new ForecastDisplay(weatherData);

        PressureDisplay pressureDisplay =
                new PressureDisplay(weatherData);

        weatherData.setMeasurements(27, 65, 1013);
        weatherData.setMeasurements(28, 70, 1010);
        weatherData.setMeasurements(26, 90, 1005);
    }
}

