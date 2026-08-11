package library.service;

import library.dto.ProfileDTO;
import library.entity.Profile;
import library.enums.ProfileRole;
import library.enums.ProfileStatus;
import library.utils.MD5Util;
import library.utils.ProfileUtil;

import java.time.LocalDateTime;

import static library.container.ComponentContainer.*;

public class AuthService {


    public  void  login(String  login,  String password){
        Profile byLogin = profileRepository.getByLogin(login);
        if (byLogin==null){
            System.out.println("Login or password wrong");
            return;
        }
        if (!(MD5Util.encode(password).equals(byLogin.getPassword()))){
            System.out.println("Login or password wrong");
            return;
        }

        if (!(byLogin.getStatus()==ProfileStatus.ACTIVE)){
            System.out.println("Wrong status");
            return;
        }

        System.out.println("***Welecome to Library***");

        currneetProfile=byLogin;
        if (byLogin.getRole()== ProfileRole.STUDENT){
            studentController.start();
        }else if(byLogin.getRole()==ProfileRole.ADMIN)  {
            adminController.start();
        }else if (byLogin.getRole()==ProfileRole.STAFF) {
            staffController.start();
        }

    }

    public void registration(Profile profile) {
        if (!ProfileUtil.isValid(profile)){
            return;
        }

        Profile byLogin = profileRepository.getByLogin(profile.getLogin());
        if (byLogin!=null){
            System.out.println("Login exist");
            return;
        }


        profile.setCreatedDate(LocalDateTime.now());
        profile.setRole(ProfileRole.STUDENT);
        profile.setStatus(ProfileStatus.ACTIVE);
        profile.setPassword(MD5Util.encode(profile.getPassword()));
        int profile1 = profileRepository.createProfile(profile);
        if (profile1==1){
            System.out.println("Registration success");
        }else {
            System.out.println("Registration failed");
        }

        System.out.println("Registration success");
    }
}




