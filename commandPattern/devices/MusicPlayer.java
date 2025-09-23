package commandPattern.devices;

public class MusicPlayer {
    private int volume = 7;

    public String play() {
        return "Music Player is playing Taylor Swift's album 'Reputation'.";
    }

    public String stop() { 
        return "Music Player stopped.";
    }

    public String decreaseVolume() {
        if (volume > 0) volume--;
        return "Music Player volume decreased to " + volume + "%.";
    }
}
