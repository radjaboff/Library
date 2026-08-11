package library.controller;

import library.entity.Book;
import library.entity.Category;

import java.sql.Date;

import static library.container.ComponentContainer.*;
import static library.utils.UtilScanner.getNum;
import static library.utils.UtilScanner.getStr;

public class BookController {


    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int choose = getNum("Enter Action");
            switch (choose) {
                case 1 -> bookList();
                case 2 -> searchBook();
                case 3 -> addBook();
                case 4 -> deleteBook();
                case 5 -> studentBookService.bookOnHand();
                case 6 -> bookHistory();
                case 7 -> studentBookService.bestBooks();
                case 0 -> loop = false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    private void bookHistory() {
        int id = getNum("Enter book id");
        studentBookService.bookHistory(id);
    }

    private void deleteBook() {
        bookService.getAllBook();
        int id = getNum("Enter book id");
        int i = bookService.deleteBook(id);
        if (i==1){
            System.out.println("Book deleted!");
        }else {
            System.out.println("Book not deleted!");
        }
    }

    private void searchBook() {
        String query = getStr("Enter query");
        System.out.println("*** Search Book ***");
        bookService.searchBook(query);
    }

    private void bookList() {
        System.out.println("*** Book List ***");
        bookService.getAllBook();
    }

    private void addBook() {
        String title = getStr("Enter book title");
        String author = getStr("Enter book author");
        categoryService.categoryList();
        int categoryId = getNum("Enter category id");
        int availableDay = getNum("Enter available day");
        String publishDate = getStr("Enter publish date('yyyy-MM-dd')");
        Book book=new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setAvailableDay(availableDay);
        book.setCategoryId(categoryId);
        book.setPublish_date(Date.valueOf(publishDate).toLocalDate());
        bookService.addBook(book);


    }

    public void showMenu() {
        System.out.println("*** Book Menu ***");
        System.out.print("""
                1.Book List
                2.Search Book
                3.Add Book
                4.Remove Book
                5.Book hand
                6.Book history
                7.Best Books
                0.Exit
                """);
    }



}
