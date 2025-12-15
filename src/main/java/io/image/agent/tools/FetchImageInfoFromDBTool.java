
package io.image.agent.tools;

import dev.langchain4j.agent.tool.Tool;
import io.image.agent.service.ImageInfoService;
import org.springframework.stereotype.Component;

@Component
public class FetchImageInfoFromDBTool {

    private final ImageInfoService imageInfoService;

    public FetchImageInfoFromDBTool(ImageInfoService imageInfoService) {
        this.imageInfoService = imageInfoService;
    }

    @Tool(name = "fetch_scene_info")
    public String fetchSceneInfo(String sceneType) {
        return imageInfoService.getInfoAsJson(sceneType);
    }
}
