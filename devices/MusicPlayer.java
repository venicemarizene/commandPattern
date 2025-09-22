package commandPattern.devices;

public class MusicPlayer {
    private int volume = 5;

    public String play() {
        return "Music Player is playing: 'Top Hits Playlist'.";
    }

    public String stop() {
        return "Music Player stopped.";
    }

    public String decreaseVolume() {
        if (volume > 0) volume--;
        return "Music Player volume decreased to level " + volume + ".";
    }
}
