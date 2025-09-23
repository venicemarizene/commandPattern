package commandPattern.commands;

import commandPattern.Command;
import commandPattern.devices.Tv;

public class PowerOn implements Command {
    private Tv tv;
    
    public PowerOn(Tv tv) {
        this.tv = tv;
    }

    @Override
    public String execute() {
        return tv.switchOn();
    }
}