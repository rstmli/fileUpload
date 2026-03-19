package az.userphoto.service;

import az.userphoto.dao.repository.GalleryRepository;
import az.userphoto.dao.repository.UserRepository;
import az.userphoto.dto.request.FileRequest;
import az.userphoto.dto.request.UserRequest;
import az.userphoto.mapper.AllMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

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
  private final S3Client s3Client;
  @Value("${cloud.aws.s3.bucket}")
  private String bucketName;


  @Transactional
  public void saveUser(UserRequest dto) throws IOException {

    var user = allMapper.dtoToEntity(dto);
    userRepository.save(user);

    String fileName = "image/" + user.getId() + "/" + dto.getPP().getOriginalFilename();

    PutObjectRequest request = PutObjectRequest.builder()
            .bucket(bucketName)
            .key(fileName)
            .contentType(dto.getPP().getContentType())
            .build();

    s3Client.putObject(
            request,
            RequestBody.fromBytes(dto.getPP().getBytes())
    );

    String url = "https://" + bucketName + ".s3.amazonaws.com/" + fileName;

    user.setPP(url);
    userRepository.save(user);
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
