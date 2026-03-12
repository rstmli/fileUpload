package az.userphoto.service;

import az.userphoto.dao.repository.GalleryRepository;
import az.userphoto.dao.repository.UserRepository;
import az.userphoto.dto.request.FileRequest;
import az.userphoto.dto.request.UserRequest;
import az.userphoto.mapper.AllMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
@RequiredArgsConstructor
public class AllService {
  private final UserRepository userRepository;
  private final GalleryRepository galleryRepository;
  private final static String path = "E:\\user\\image";
  private final AllMapper allMapper;

  @Transactional
  public void saveUser(UserRequest dto) throws IOException {

    var user = allMapper.dtoToEntity(dto);
    userRepository.save(user);
    String url = "image/" + user.getId() + "/" + dto.getPP().getOriginalFilename();
    user.setPP(url);

    Files.createDirectories(Path.of("E:\\user\\image\\" + user.getId()));
    File dist = new File(path + "/" + user.getId() + "/" + dto.getPP().getOriginalFilename());
    dto.getPP().transferTo(dist);
  }

  public void saveGallery(FileRequest dto) throws IOException {
    var user = userRepository.findById(dto.getUserId()).orElseThrow(
            () -> new RuntimeException("user not found")
    );
    File dist = new File(path + "/" + user.getId() + "/" + dto.getFile().getOriginalFilename());
    dto.getFile().transferTo(dist);
    String url = "image/" + user.getId() + "/" + dto.getFile().getOriginalFilename();
    var gallery = allMapper.dtoToGalleryEntity(user,url);
    galleryRepository.save(gallery);


  }


}
