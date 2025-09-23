package commandPattern.commands;

import commandPattern.Command;
import commandPattern.devices.MusicPlayer;

public class StopMusic implements Command {
    private MusicPlayer player;

    public StopMusic (MusicPlayer player) {
        this.player = player;
    }

    @Override
    public String execute() {
        return player.stop();
    }
}