package codegym.com.uploadmusic.controller;

import codegym.com.uploadmusic.model.Song;
import codegym.com.uploadmusic.model.SongForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class MusicController {

    private static final List<Song> songList = new ArrayList<>();
    private static int currentId = 1;

    private static final String UPLOAD_DIR = "C:/Users/ADMIN/Music/spring-upload-music/";

    // Checkbox genres data
    private List<String> getAvailableGenres() {
        return Arrays.asList("Pop", "Rock", "R&B", "Jazz", "Classical", "Hip Hop", "Country", "Electronic");
    }

    @GetMapping(value = {"/", "/upload"})
    public ModelAndView showUploadForm() {
        ModelAndView modelAndView = new ModelAndView("upload");
        modelAndView.addObject("songForm", new SongForm());
        modelAndView.addObject("availableGenres", getAvailableGenres());
        return modelAndView;
    }

    @PostMapping("/upload")
    public ModelAndView handleUpload(@ModelAttribute("songForm") SongForm songForm, RedirectAttributes redirectAttributes) {
        MultipartFile file = songForm.getFile();
        String originalFileName = file.getOriginalFilename();
        
        // Validate file extension
        if (originalFileName == null || (!originalFileName.endsWith(".mp3") && !originalFileName.endsWith(".wav") 
                && !originalFileName.endsWith(".ogg") && !originalFileName.endsWith(".m4p"))) {
            ModelAndView modelAndView = new ModelAndView("upload");
            modelAndView.addObject("message", "Invalid file extension! Only .mp3, .wav, .ogg, .m4p are allowed.");
            modelAndView.addObject("availableGenres", getAvailableGenres());
            return modelAndView;
        }

        try {
            // Ensure directory exists
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Save file
            String filePath = UPLOAD_DIR + originalFileName;
            file.transferTo(new File(filePath));

            // Create Song object and save
            Song song = new Song(currentId++, songForm.getSongName(), songForm.getArtist(), songForm.getGenres(), originalFileName);
            songList.add(song);

            redirectAttributes.addFlashAttribute("successMessage", "Song uploaded successfully!");
            return new ModelAndView("redirect:/list");

        } catch (IOException e) {
            e.printStackTrace();
            ModelAndView modelAndView = new ModelAndView("upload");
            modelAndView.addObject("message", "Error uploading file: " + e.getMessage());
            modelAndView.addObject("availableGenres", getAvailableGenres());
            return modelAndView;
        }
    }

    @GetMapping("/list")
    public ModelAndView showList() {
        ModelAndView modelAndView = new ModelAndView("list");
        modelAndView.addObject("songs", songList);
        return modelAndView;
    }
}
