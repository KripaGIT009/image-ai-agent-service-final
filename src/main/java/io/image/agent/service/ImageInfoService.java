
package io.image.agent.service;

import io.image.agent.repository.ImageInfoRepository;
import org.springframework.stereotype.Service;

@Service
public class ImageInfoService {

    private final ImageInfoRepository repo;

    public ImageInfoService(ImageInfoRepository repo) {
        this.repo = repo;
    }

    public String getInfoAsJson(String sceneType) {
        return repo.findByImageType(sceneType)
                .map(info -> "{"
                        + "\"title\": \"" + info.getTitle() + "\"," 
                        + " \"description\": \"" + info.getDescription() + "\""
                        + "}")
                .orElse("{ \"error\": \"Scene type not found in database\" }");
    }
}
