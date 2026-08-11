package library.controller;

import library.enums.ProfileRole;
import library.enums.ProfileStatus;

import static library.utils.UtilScanner.*;
import static library.container.ComponentContainer.*;
public class StudentProfileController {

    public  void start(){
        boolean loop=true;
        while (loop){
            showMenu();
            int choose=getNum("Enter Action");
            switch (choose) {
                case 1 -> studentList();
                case 2 -> searchStudent();
                case 3 -> blockStudent();
                case 4 -> activeStudent();
                case 5 -> {}
                case 6 -> {}
                case 0 -> loop=false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    private void activeStudent() {
        int id = getNum("Enter profile id");
        profileService.changeStudentStatus(id, ProfileStatus.ACTIVE);
    }

    private void blockStudent() {
        int id = getNum("Enter profile id");
        profileService.changeStudentStatus(id, ProfileStatus.BLOCK);
    }

    private void searchStudent() {
        String query = getStr("Enter query (id,name,surname,login,phone)");
        System.out.println("*** Search Result ***");
        profileService.search(query, ProfileRole.STUDENT);

    }

    private void studentList() {
        profileService.studentList();
    }

    public static void showMenu() {

        System.out.println("*** Student Menu ***");
        System.out.print("""
                1.Student List
                2.Search Student
                3.Block student status
                4.Activate student status
                5.Student by book
                5.Books on hand
                6.Take book history
                0.Exit
                """);

    }


}
