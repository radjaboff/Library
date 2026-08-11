package library.utils;

import library.dto.ProfileDTO;
import library.entity.Profile;

public class ProfileUtil {

    public static boolean isValid(Profile profile){
        if (profile.getName()==null || profile.getName().isBlank() || profile.getName().length()<2){
            System.out.println("Name is invalid");
            return  false;
        }

        if (profile.getSurname()==null || profile.getSurname().isBlank() || profile.getSurname().length()<2){
            System.out.println("Surname is invalid");
            return  false;
        }
        if (profile.getPassword()==null || profile.getPassword().isBlank()|| profile.getPassword().length()<5){
            System.out.println("Password is invalid");
            return  false;
        }
        if (profile.getLogin()==null || profile.getLogin().isBlank() || profile.getLogin().length()<3){
            System.out.println("Login is invalid");
            return  false;
        }
        if (profile.getPhone()==null || profile.getPhone().isBlank() || profile.getPhone().length()!=12 || !profile.getPhone().startsWith("998") || !isOnlyNumber(profile.getPhone())){
            System.out.println("Phone is invalid");
            return  false;
        }

        return  true;

    }

    public static boolean isOnlyNumber(String input){
        char[] chars=input.toCharArray();
        for (char aChar : chars) {
            if (!Character.isDigit(aChar)){
                return false;
            }
        }
        return true;
    }


}
