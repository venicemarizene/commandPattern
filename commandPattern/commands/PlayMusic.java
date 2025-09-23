package commandPattern.commands;

import commandPattern.Command;
import commandPattern.devices.MusicPlayer;

public class PlayMusic implements Command {
    private  MusicPlayer player;

    public PlayMusic (MusicPlayer player) {
        this.player = player;
    }

    @Override
    public String execute() {
        return player.play();
    }
}