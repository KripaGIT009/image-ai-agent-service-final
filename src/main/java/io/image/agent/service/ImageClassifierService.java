
package io.image.agent.service;

import org.springframework.stereotype.Service;

@Service
public class ImageClassifierService {

    /**
     * Hybrid classification:
     * 1. Try OpenAI Vision (implemented later)
     * 2. Fallback to local ML model
     */
    public String classifyHybrid(byte[] imageBytes) {
        // Placeholder: OpenAI Vision call will be inserted later
        // For now, return "indoor" as a dummy value
        return "indoor";
    }
}
