package codegym.com.uploadmusic.model;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public class SongForm {
    private String songName;
    private String artist;
    private List<String> genres;
    private MultipartFile file;

    public SongForm() {
    }

    public SongForm(String songName, String artist, List<String> genres, MultipartFile file) {
        this.songName = songName;
        this.artist = artist;
        this.genres = genres;
        this.file = file;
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

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
