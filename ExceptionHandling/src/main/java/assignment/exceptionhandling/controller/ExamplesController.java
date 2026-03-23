package assignment.exceptionhandling.controller;

import assignment.exceptionhandling.exception.InvalidFileNameException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.io.IOException;

@RestController
@RequestMapping("/example")
public class ExamplesController {

    @GetMapping
    public ResponseEntity<String> example() {
        return ResponseEntity.ok("This is a test");
    }

    //Example with Files.
    @GetMapping("/file/{filename}")
    public ResponseEntity<?> getFileName(@PathVariable String filename) throws IOException {
        if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
            throw new InvalidFileNameException(filename);
        }
        try (FileInputStream fs = new FileInputStream("c:/AFILE/" + filename)) {
            return ResponseEntity.ok(new String(fs.readAllBytes()));
        }
    }

    //Example with division.
    @GetMapping("/div/{divnum1}/{divnum2}")
    public ResponseEntity<?> getDivNumber(@PathVariable int divnum1, @PathVariable int divnum2) {
        return ResponseEntity.ok(divnum1 / divnum2);
    }

    //Example with a loop.
    @GetMapping("/loop/{loopnum}")
    public ResponseEntity<Integer> getLoopNumber(@PathVariable int loopnum) {
        int x = 0;
        for (int i = 0; i < loopnum; i++) {
            x++;
        }
        return ResponseEntity.ok(x);
    }
}