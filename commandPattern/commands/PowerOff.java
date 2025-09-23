package commandPattern.commands;

import commandPattern.Command;
import commandPattern.devices.Tv;

public class PowerOff implements Command {
    private Tv tv;

    public PowerOff(Tv tv) {
        this.tv = tv;
    }

    @Override
    public String execute() {
        return tv.switchOff();
    }
}