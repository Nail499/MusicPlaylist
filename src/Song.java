

public class Song {
    public String title;
    private String artist;
    private int duration;



    public String toString() {
        return "title: " + title + ", artist: " + artist + ", duration: " + duration;
    }



    public Song(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }
}
