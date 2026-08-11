package library.service;
import  static  library.container.ComponentContainer.*;

import library.entity.Book;
import library.entity.Category;
import library.entity.Profile;
import library.entity.StudentBook;
import library.enums.StudentBookStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class StudentBookService {


    public void takeBook(Integer byId) {
        Book byId1 = bookRepository.getById(byId);
        if (byId1==null){
            System.out.println("Book Not Found");
            return;
        }
        List<StudentBook> studentBookList = studentBookRepository.studentBookOnHand(currneetProfile.getId());
        if (studentBookList.size()>=5){
            System.out.println("Limit Exceeded");
            return;
        }

        StudentBook studentBook=new StudentBook();
        studentBook.setBookId(byId);
        studentBook.setStudentId(currneetProfile.getId());
        studentBook.setCreatedDate(LocalDateTime.now());
        studentBook.setStatus(StudentBookStatus.TAKEN);
        studentBook.setDeadline(LocalDate.now().plusDays(byId1.getAvailableDay()));
        int save = studentBookRepository.save(studentBook);
        if (save==1){
            System.out.println("Book Saved Successfully");
        }else  {
            System.out.println("Book Save Error");
        }

    }


    public   void bookOnHandByStudent(){
        List<StudentBook> studentBookList = studentBookRepository.studentBookOnHand(currneetProfile.getId());
        for (StudentBook st:studentBookList){
            String title=st.getBook().getTitle();
            String author=st.getBook().getAuthor();
            Integer availableDay=st.getBook().getAvailableDay();
            String category_name=st.getCategory().getName();
            LocalDateTime created_date=st.getCreatedDate();
            LocalDateTime deadLine=created_date.plusDays(availableDay);

            String  str=String.format("%s, %s, %s,%s, %s, %s", st.getBook().getId(),title, author, category_name, created_date,deadLine);
            System.out.println(str);
        }
    }

    public void returnedBook(Integer byId) {
        int i = studentBookRepository.returnedBook2(currneetProfile.getId(), byId);
        if (i==1){
            System.out.println("Book Returned Successfully");
        }else  {
            System.out.println("Book Returned Error");
        }
    }


    public void takenBookHistory() {
        List<StudentBook> studentBookList = studentBookRepository.takenBookHistory(currneetProfile.getId());
        for (StudentBook st:studentBookList){
            String title=st.getBook().getTitle();
            String author=st.getBook().getAuthor();
            /*Integer availableDay=st.getBook().getAvailableDay();*/
            String category_name=st.getCategory().getName();
            LocalDateTime created_date=st.getCreatedDate();
            /*LocalDateTime deadLine=created_date.plusDays(availableDay);*/

            String  str=String.format("%s, %s, %s,%s, %s - %s", st.getBook().getId(),title, author, category_name, created_date,st.getReturnedDate());
            System.out.println(str);
        }
    }

    public void bookOnHand() {
        List<StudentBook> studentBookList = studentBookRepository.bookOnHand();
        for (StudentBook st:studentBookList){
            Book book=st.getBook();

            Profile profile=st.getProfile();

            String category_name=st.getCategory().getName();


            String  str=String.format("%s, %s, %s,%s, %s ,%s,%s,%s,%s",book.getId(),book.getTitle(),book.getAuthor(),category_name,st.getCreatedDate(),st.getDeadline(),profile.getName(),profile.getSurname(),profile.getPhone() );
            System.out.println(str);
        }
    }

    public void bookHistory(int id) {
        List<StudentBook> studentBookList = studentBookRepository.bookHistory(id);
        for (StudentBook st:studentBookList){
            Profile profile=st.getProfile();
            String  str=String.format(" %s ,%s,%s,%s,%s",st.getCreatedDate(),st.getReturnedDate(),profile.getName(),profile.getSurname(),profile.getPhone() );
            System.out.println(str);
        }
    }

    public void bestBooks() {
        List<StudentBook> studentBookList = studentBookRepository.bestBook();
        for (StudentBook st:studentBookList){
            Category category=st.getCategory();
            Book book=st.getBook();
            String  str=String.format(" %s ,%s,%s,%s,%s",book.getId(),book.getTitle(),book.getAuthor(),category.getName(),st.getTaken_count() );
            System.out.println(str);
        }

    }
}
