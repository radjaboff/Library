package library.service;

import library.entity.Book;
import library.entity.Category;

import java.time.LocalDateTime;
import java.util.List;

import static library.container.ComponentContainer.*;

public class BookService {


    public void addBook(Book book) {
        if (!check(book)){
            System.out.println("Book invalid");
            return;
        }
        Category category = categoryRepository.getById(book.getCategoryId());
        if (category==null){
            System.out.println("Category not found");
            return;
        }

        book.setUchgan(true);
        book.setCreated_date(LocalDateTime.now());

        int i = bookRepository.saveBook(book);
        if (i==1){
            System.out.println("Book saved");
        }else {
            System.out.println("Book not saved");
        }

    }


    public  boolean check(Book book){
        if (book.getTitle()==null || book.getTitle().isBlank() || book.getTitle().length()<=3){
            System.out.println("Title invalid");
            return  false;
        }

        if (book.getAuthor()==null || book.getAuthor().isBlank() || book.getAuthor().length()<=3){
            System.out.println("Author invalid");
            return  false;
        }
        if (book.getAvailableDay()==null || book.getAvailableDay()<=0){
            System.out.println("Available day invalid");
            return  false;
        }

        return  true;
    }


    public void getAllBook() {
        List<Book> allCategory = bookRepository.getAllBook();
        for (Book book : allCategory) {
            System.out.println(book);
        }
    }

    public void searchBook(String query) {
        List<Book> searchList = bookRepository.search(query);
        for (Book book : searchList) {
            System.out.println(book);
        }

    }

    public int deleteBook(int id) {
       return bookRepository.deleteBook(id);
    }


    public void byCategoryId(Integer categoryId) {
        List<Book> searchList = bookRepository.getAllByCategoryID(categoryId);
        for (Book book : searchList) {
            System.out.println(book);
        }
    }
}
