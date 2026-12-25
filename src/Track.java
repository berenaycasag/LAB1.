public class Track {
    private String title;
    private String artist;
    private int durationSeconds;
    private boolean isExplicit;
    public Track(String title, String artist, int durationSeconds, boolean isExplicit) {
        this.title = title;
        this.artist = artist;
        if (durationSeconds < 0) {
            System.out.println("Warning: Invalid duration. Setting to 0.");
            this.durationSeconds = 0;
        } else {
            this.durationSeconds = durationSeconds;
        }
        this.isExplicit = isExplicit;
    }
    public Track(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = 0;
        this.isExplicit = false;
    }
    public Track(String title) {
        this.title = title;
        this.artist = "Unknown Artist";
        this.durationSeconds = 0;
        this.isExplicit = false;
    }
    public Track() {
        this.title = "Unknown Title";
        this.artist = "Unknown Artist";
        this.durationSeconds = 0;
        this.isExplicit = false;
    }
    public String getTitle() {
        return title;
    }
    public String getArtist() {
        return artist;
    }
    public int getDurationSeconds() {
        return durationSeconds;
    }
    public boolean isExplicit() {
        return isExplicit;
    }
    public String getDurationFormatted() {
        int min = durationSeconds / 60;
        int sec = durationSeconds % 60;
        if (sec < 10) {
            return min + ":0" + sec;
        } else {
            return min + ":" + sec;
        }
    }
    @Override
    public String toString() {
        String output = "\"" + title + "\" by " + artist + " [" + getDurationFormatted() + "]";
        if (isExplicit) {
            output = output + " [EXPLICIT]";
        }
        return output;
    }
    public static void main(String[] args) {
        Track t1 = new Track("Starboy", "The Weeknd", 230, true);
        Track t2 = new Track("Yellow", "Coldplay", 269, false);
        Track t3 = new Track("Short Song", "Artist", 65, false);
        Track t4 = new Track();
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
    }
}