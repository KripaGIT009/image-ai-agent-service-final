
package io.image.agent.controller;

import io.image.agent.agent.SingleReActImageAgent;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/image")
public class ImageController {

    private final SingleReActImageAgent agent;

    public ImageController(SingleReActImageAgent agent) {
        this.agent = agent;
    }

    /**
     * Upload an image and get scene classification + DB info.
     */
    @PostMapping(
        value = "/analyze",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> analyzeImage(@RequestParam("file") MultipartFile file) throws Exception {
        byte[] imageBytes = file.getBytes();
        String result = agent.analyze(imageBytes);
        return ResponseEntity.ok(result);
    }
}
