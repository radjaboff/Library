package library.entity;
import library.enums.StudentBookStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class StudentBook {
    private  Integer id;
    private  Integer studentId;
    private  Integer bookId;
    private  Book  book;
    private Category category;
    private LocalDateTime createdDate;
    private LocalDateTime returnedDate;
    private LocalDate deadline;
    private StudentBookStatus status;
    private Profile profile;
    private Integer taken_count;
}
