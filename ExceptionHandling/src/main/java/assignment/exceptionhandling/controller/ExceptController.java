package assignment.exceptionhandling.controller;

import assignment.exceptionhandling.exception.InvalidFileNameException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

@RestController
@RequestMapping("/example")
public class ExceptController {

    @GetMapping
    public ResponseEntity<String> example() {
        return ResponseEntity.ok("This is a test");
    }

    //Example with Files.
    @GetMapping("/file/{filename}")
    public ResponseEntity<?> getFileName(@PathVariable String filename) {
        if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
            throw new InvalidFileNameException(filename);
        }
        try (FileInputStream fs = new FileInputStream("c:/AFILE/" + filename)) {
            byte[] b = fs.readAllBytes();
            return ResponseEntity.ok(new String(b));
        } catch (FileNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Example with division.
    @GetMapping("/div/{divnum1}/{divnum2}")
    public ResponseEntity<?> getDivNumber(@PathVariable int divnum1, @PathVariable int divnum2) {
        try {
            return ResponseEntity.ok(divnum1 / divnum2);
        } catch (ArithmeticException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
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