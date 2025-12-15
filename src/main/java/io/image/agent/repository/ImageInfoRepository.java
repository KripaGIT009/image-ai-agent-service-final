
package io.image.agent.repository;

import io.image.agent.entity.ImageInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ImageInfoRepository extends JpaRepository<ImageInfo, Long> {

    Optional<ImageInfo> findByImageType(String imageType);
}
