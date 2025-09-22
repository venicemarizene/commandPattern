package commandPattern;

import commandPattern.devices.*;
import commandPattern.commands.*;

public class ViewerApp {
    public static void main(String[] args) {
        RemoteControl rc = new RemoteControl();
        Tv tv = new Tv();
        Light light = new Light();
        Thermostat thermostat = new Thermostat();
        MusicPlayer music = new MusicPlayer();

        rc.setCommand(new PowerOn(tv));
        rc.clickButton();
        rc.setCommand(new PowerOff(tv));
        rc.clickButton();

        rc.setCommand(new LightOn(light));
        rc.clickButton();
        rc.setCommand(new LightOff(light));
        rc.clickButton();

        rc.setCommand(new IncreaseTemperature(thermostat));
        rc.clickButton();
        rc.setCommand(new DecreaseTemperature(thermostat));
        rc.clickButton();

        rc.setCommand(new MusicPlay(music));
        rc.clickButton();
        rc.setCommand(new DecreaseVolume(music));
        rc.clickButton();
        rc.setCommand(new MusicStop(music));
        rc.clickButton();
    }
}