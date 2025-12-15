package io.image.agent.service;

import io.image.agent.entity.ImageInfo;
import io.image.agent.repository.ImageInfoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;

public class ImageInfoServiceTest {

    @Test
    void returnsJsonWhenFound() {
        ImageInfoRepository repo = Mockito.mock(ImageInfoRepository.class);
        ImageInfo info = new ImageInfo();
        info.setTitle("T");
        info.setDescription("D");
        Mockito.when(repo.findByImageType(anyString())).thenReturn(Optional.of(info));

        ImageInfoService svc = new ImageInfoService(repo);
        String json = svc.getInfoAsJson("indoor");
        assertThat(json).contains("\"title\": \"T\"");
        assertThat(json).contains("\"description\": \"D\"");
    }

    @Test
    void returnsErrorWhenMissing() {
        ImageInfoRepository repo = Mockito.mock(ImageInfoRepository.class);
        Mockito.when(repo.findByImageType(anyString())).thenReturn(Optional.empty());

        ImageInfoService svc = new ImageInfoService(repo);
        String json = svc.getInfoAsJson("unknown");
        assertThat(json).contains("error");
    }
}
