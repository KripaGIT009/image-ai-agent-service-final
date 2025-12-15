
package io.image.agent.agent;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import io.image.agent.tools.ImageClassifierTool;
import io.image.agent.tools.FetchImageInfoFromDBTool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SingleReActImageAgent {

    private final ImageClassifierTool classifier;
    private final FetchImageInfoFromDBTool dbTool;
    private final OpenAiChatModel model;

    public SingleReActImageAgent(ImageClassifierTool classifier,
                                 FetchImageInfoFromDBTool dbTool,
                                 OpenAiChatModel model) {
        this.classifier = classifier;
        this.dbTool = dbTool;
        this.model = model;
    }

    interface Agent {
        String analyze(byte[] image);
    }

    @Value("${openai.apiKey:}")
    private String apiKey;

    public String analyze(byte[] image) {
        // If OpenAI API key is present, use LangChain4j agent
        if (apiKey != null && !apiKey.isBlank() && model != null) {
            Agent agent = AiServices.builder(Agent.class)
                    .chatLanguageModel(model)
                    .addTool(classifier)
                    .addTool(dbTool)
                    .build();
            return agent.analyze(image);
        }

        // Fallback: local classify + DB lookup
        String scene = classifier.classifyScene(image);
        String infoJson = dbTool.fetchSceneInfo(scene);
        return String.format("{\"scene\": \"%s\", \"info\": %s}", scene, infoJson == null ? "null" : infoJson);
    }
}
