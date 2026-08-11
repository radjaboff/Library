package library.controller;

import static library.container.ComponentContainer.*;

import static library.utils.UtilScanner.getNum;
import static library.utils.UtilScanner.getStr;

public class StudentController {

    public  void start(){
        System.out.println("Mazgi shu kitoblani olgansan tezroq qayt");
        studentBookService.bookOnHandByStudent();
        boolean loop=true;
        while (loop){
            showMenu();
            int choose=getNum("Enter Action");
            switch (choose) {
                case 1 -> bookService.getAllBook();
                case 2 -> searchBook();
                case 3 -> takeBook();
                case 4 -> returnedBook();
                case 5 -> studentBookService.bookOnHandByStudent();
                case 6 -> studentBookService.takenBookHistory();
                case 0 -> loop=false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    private void returnedBook() {
        Integer byId = getNum("Enter book id");
        studentBookService.returnedBook(byId);
    }


    private void takeBook() {
        Integer byId = getNum("Enter book id");
        studentBookService.takeBook(byId);

    }


    private void searchBook() {
        String query = getStr("Enter query");
        System.out.println("*** Search Book ***");
        bookService.searchBook(query);
    }

    public static void showMenu() {

        System.out.println("*** Student Menu ***");
        System.out.print("""
                1.BookList
                2.Search
                3.Take book
                4.Return book
                5.Books on hand
                6.Take book history
                0.Exit
                """);

    }
}
