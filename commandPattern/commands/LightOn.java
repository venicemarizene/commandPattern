package commandPattern.commands;

import commandPattern.Command;
import commandPattern.devices.Light;

public class LightOn implements Command {
    private Light light;
    
    public LightOn (Light light) { 
        this.light = light; 
    }

    @Override 
    public String execute() { 
        return light.turnOn(); 
    }
}
