package io.image.agent.controller;

import io.image.agent.entity.ImageInfo;
import io.image.agent.repository.ImageInfoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/image/info")
public class ImageInfoController {

    private final ImageInfoRepository repo;

    public ImageInfoController(ImageInfoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<ImageInfo> list() {
        return repo.findAll();
    }

    @PostMapping
    public ImageInfo create(@RequestBody ImageInfo info) {
        info.setId(null);
        return repo.save(info);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
