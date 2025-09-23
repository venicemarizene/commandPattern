package commandPattern.commands;

import commandPattern.Command;
import commandPattern.devices.MusicPlayer;

public class DecreaseVolume implements Command {
    private MusicPlayer player;
    
    public DecreaseVolume(MusicPlayer player) { 
        this.player = player; 
    }

    @Override
    public String execute() {
        return player.decreaseVolume();
    }
}
