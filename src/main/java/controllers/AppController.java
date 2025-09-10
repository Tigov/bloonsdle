package controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//initial screen for the app, immediately start playing the game
@RestController
@RequestMapping("/api/play")
public class AppController {

    @GetMapping("/begin")
    public ResponseEntity<?> playGame(){
        return ResponseEntity.ok().build();
    }

}
