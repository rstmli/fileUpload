package az.userphoto.dao.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "PPP_gallery_entity_jet")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GalleryEntity
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String url;
  @ManyToOne
  @JoinColumn(name = "user_id")
  UserEntity user;
}
