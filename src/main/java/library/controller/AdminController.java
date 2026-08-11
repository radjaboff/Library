package library.controller;

import static library.container.ComponentContainer.*;

public class AdminController {

    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int choose = library.utils.UtilScanner.getNum("Enter Action");
            switch (choose) {
                case 1 -> bookController.start();
                case 2 -> categoryController.start();
                case 3 -> studentProfileController.start();
                case 4 -> profileController.start();
                case 0 -> loop = false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    public static void showMenu() {
        System.out.println("*** Admin Menu ***");
        System.out.print("""
                1.Book
                2.Category
                3.Student
                4.Profile
                0.Exit
                """);
    }

}
