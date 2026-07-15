package codegym.com.uploadmusic.model;

import java.util.List;

public class Song {
    private int id;
    private String songName;
    private String artist;
    private List<String> genres;
    private String filePath;

    public Song() {
    }

    public Song(int id, String songName, String artist, List<String> genres, String filePath) {
        this.id = id;
        this.songName = songName;
        this.artist = artist;
        this.genres = genres;
        this.filePath = filePath;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSongName() {
        return songName;
    }

    public void setSongName(String songName) {
        this.songName = songName;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
