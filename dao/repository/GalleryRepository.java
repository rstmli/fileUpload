package az.userphoto.dao.repository;

import az.userphoto.dao.entity.GalleryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GalleryRepository extends JpaRepository<GalleryEntity,Long> {
}
