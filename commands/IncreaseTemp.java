package commandPattern.commands;
import commandPattern.Command;
import commandPattern.devices.Thermostat;

public class IncreaseTemp implements Command {
    private devices.Thermostat thermostat;

    public IncreaseTemp (Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    @Override
    public String execute() {
        return thermostat.increaseTemp();
    }
}