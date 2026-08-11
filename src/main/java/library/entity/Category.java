package library.entity;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString(exclude = {"uchgan"})
public class Category {
    private  Integer id;
    private String name;
    private LocalDateTime createdDate;
    private  boolean uchgan;
}
