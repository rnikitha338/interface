package task4;

import java.util.function.Function;

class SensorData {
    private double temperature;
    private double humidity;

    public SensorData(double temperature, double humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }
}

public class main {
    public static void main(String[] args) {
        double threshold = 25.0;

        SensorData data = new SensorData(28.5, 60.0);

        Function<SensorData, Double> extractTemperature = new Function<SensorData, Double>() {
            @Override
            public Double apply(SensorData Data) {
                return Data.getTemperature();
            }
        };

        Function<Double, Boolean> checkThreshold = new Function<Double, Boolean>() {
            @Override
            public Boolean apply(Double temp) {
                return temp > threshold;
            }
        };

        Double extractedTemp = extractTemperature.apply(data);
        System.out.println("Extracted Temperature: " + extractedTemp);

        Boolean isAboveThreshold = checkThreshold.apply(extractedTemp);
        System.out.println("Is temperature above threshold? " + isAboveThreshold);
    }
}
