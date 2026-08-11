package library.controller;
import library.dto.ProfileDTO;
import library.entity.Profile;
import library.repository.TableRepository;
import library.service.InitService;
import static library.container.ComponentContainer.*;
import  static  library.utils.UtilScanner.*;



public class MainController {

    public  void start(){
        TableRepository tableRepository=new TableRepository();
        InitService initService=new InitService();

        tableRepository.createTable();
        initService.initAdmin();
        initService.initStudent();
        boolean loop=true;
        while (loop){
            showMenu();
            int choose=getNum("Enter Action");
            switch (choose) {
                case 1 -> bookService.getAllBook();
                case 2 -> searchBook();
                case 3 -> byCategory();
                case 4 -> login();
                case 5 -> registration();
                case 0 -> loop=false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }


    private  void byCategory(){
        bookService.getAllBook();
        Integer categoryId = getNum("Enter Category id");
        bookService.byCategoryId(categoryId);

    }


    private void searchBook() {
        String query = getStr("Enter query");
        System.out.println("*** Search Book ***");
        bookService.searchBook(query);
    }

    private  void registration() {
        String name = getStr("Enter name");
        String surname = getStr("Enter surname");
        String login = getStr("Enter login");
        String password = getStr("Enter password");
        String phone = getStr("Enter phone");
        Profile profile=new Profile();
        profile.setName(name);
        profile.setSurname(surname);
        profile.setLogin(login);
        profile.setPassword(password);
        profile.setPhone(phone);
        authService.registration(profile);
    }

    private  void login() {
        String login= getStr("Enter login");
        String password= getStr("Enter password");
        authService.login(login,password);
    }


    public static void  showMenu(){
        System.out.println("*** Main Menu ***");
        System.out.print("""
                1.BookList
                2.Search
                3.By category
                4.Login
                5.Registration
                0.Exit
                """);
    }

}
