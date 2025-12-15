
package io.image.agent.tools;

import dev.langchain4j.agent.tool.Tool;
import io.image.agent.service.ImageClassifierService;
import org.springframework.stereotype.Component;

@Component
public class ImageClassifierTool {

    private final ImageClassifierService classifierService;

    public ImageClassifierTool(ImageClassifierService classifierService) {
        this.classifierService = classifierService;
    }

    @Tool(name = "classify_scene")
    public String classifyScene(byte[] imageBytes) {
        return classifierService.classifyHybrid(imageBytes);
    }
}
