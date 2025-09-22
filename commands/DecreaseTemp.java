package commandPattern.commands;
import commandPattern.Command;
import commandPattern.devices.Thermostat;

import devices.Thermostat;

public class DecreaseTemp implements Command {
    private Thermostat thermostat;

    public DecreaseTemp (Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    @Override
    public String execute() {
        return thermostat.decreaseTemp();
    }
}