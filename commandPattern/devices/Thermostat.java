package commandPattern.devices;

public class Thermostat {
    private int temp = 24;

    public String increaseTemp() {
        temp ++;
        return "Thermostat temperature increased to " + temp + "°C.";
    }

    public String decreaseTemp() {
        temp--;
        return "Thermostat temperature decreased to " + temp + "°C.";
    }
}