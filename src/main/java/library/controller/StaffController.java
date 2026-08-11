package library.controller;
import  static library.container.ComponentContainer.*;
public class StaffController {
    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int choose = library.utils.UtilScanner.getNum("Enter Action");
            switch (choose) {
                case 1 -> {}
                case 2 ->studentProfileController.start();
                case 0 -> loop = false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    public static void showMenu() {
        System.out.println("*** Admin Menu ***");
        System.out.print("""
                1.Book
                2.Student
                0.Exit
                """);
    }
}
