package az.userphoto.controller;


import az.userphoto.dto.request.FileRequest;
import az.userphoto.dto.request.UserRequest;
import az.userphoto.service.AllService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RequiredArgsConstructor
@RequestMapping("api/v1/")
@RestController
public class AllController {
  private final AllService allService;

  @PostMapping("/user/save")
  public void saveUSer(@ModelAttribute UserRequest dto) throws IOException {
    allService.saveUser(dto);
  }
  @PostMapping("/gallery/save")
  public void saveGallery(@ModelAttribute FileRequest dto) throws IOException {
    allService.saveGallery(dto);
  }
}
