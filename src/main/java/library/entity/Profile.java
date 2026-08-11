package library.entity;

import library.enums.ProfileRole;
import library.enums.ProfileStatus;
import lombok.*;
import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"password",})

public class Profile {
    private Integer id;
    private  String name;
    private  String surname;
    private  String login;
    private  String password;
    private  String phone;
    private ProfileStatus status;
    private ProfileRole role;
    private LocalDateTime createdDate;
}
