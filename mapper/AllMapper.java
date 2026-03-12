package az.userphoto.mapper;

import az.userphoto.dao.entity.GalleryEntity;
import az.userphoto.dao.entity.UserEntity;
import az.userphoto.dto.request.UserRequest;
import org.springframework.stereotype.Component;

@Component
public class AllMapper {

  public UserEntity dtoToEntity(UserRequest dto){
    return UserEntity.builder()
            .name(dto.getName())
            .surname(dto.getSurname())
            .age(dto.getAge())
            .build();
  }
  public GalleryEntity dtoToGalleryEntity(UserEntity entity,String url){
    return GalleryEntity.builder()
            .user(entity)
            .url(url)
            .build();
  }

}
