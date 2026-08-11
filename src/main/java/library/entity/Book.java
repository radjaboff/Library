package library.entity;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString(exclude = {"uchgan","created_date","publish_date","availableDay","categoryId"})
public class Book {
     private Integer id;
     private String  title;
     private String  author;
     private Integer categoryId;
     private LocalDate publish_date;
     private Integer availableDay;
     private boolean uchgan;
     private LocalDateTime created_date;
     private  String category_name;
}
