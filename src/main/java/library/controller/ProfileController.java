package library.controller;

import library.entity.Profile;
import library.enums.ProfileRole;
import library.utils.UtilScanner.*;

import static library.container.ComponentContainer.profileService;
import static library.utils.UtilScanner.*;

public class ProfileController {


    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int choose = getNum("Enter Action");
            switch (choose) {
                case 1 -> profileList();
                case 2 -> searchProfile();
                case 3 -> changeStatus();
                case 4 -> addProfile();
                case 0 -> loop = false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    private void profileList() {
        System.out.println("*** Profile List ***");
        profileService.getAllProfile();
    }

    private void searchProfile() {
        String query = getStr("Enter query (id,name,surname,login,phone)");
        System.out.println("*** Search Result ***");
        profileService.search(query,ProfileRole.ADMIN,ProfileRole.STAFF);

    }

    private void changeStatus() {
        profileService.getAllProfile();
        int id = getNum("Enter profile id");
        profileService.changeStatus(id);
    }

    private void addProfile() {
        String name = getStr("Enter Name");
        String surname = getStr("Enter Surname");
        String login = getStr("Enter Login");
        String password = getStr("Enter Password");
        String phone = getStr("Enter Phone");
        String role = getStr("Enter Role (STAFF, ADMIN)");
        ProfileRole profileRole;
        try {
            profileRole=ProfileRole.valueOf(role);
        }catch (RuntimeException e){
            System.out.println("Mazgi tugri role kiritilmadi");
            return;
        }

        Profile profile =new Profile();
        profile.setName(name.trim());
        profile.setSurname(surname.trim());
        profile.setLogin(login.trim());
        profile.setPassword(password.trim());
        profile.setPhone(phone.trim());
        profile.setRole(profileRole);
        profileService.addProfile(profile);
    }

    public void showMenu() {
        System.out.println("*** Profile Menu ***");
        System.out.print("""
                1. Profile list
                2. Search profile
                3. Change profile status
                4. Profile add
                0. Exit
                """);
    }

}
