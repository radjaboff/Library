package library.service;

import library.entity.Profile;
import library.enums.ProfileRole;
import library.enums.ProfileStatus;
import library.utils.MD5Util;
import java.time.LocalDateTime;
import static library.container.ComponentContainer.*;

public class InitService {


    public  void  initAdmin(){
        String  login="adminjon";
        Profile profile = profileRepository.getByLogin("adminjon");
        if (profile==null){
            Profile admin=new Profile();
            admin.setName("Admin");
            admin.setSurname("Adminov");
            admin.setLogin(login);
            admin.setPassword(MD5Util.encode("12345"));
            admin.setPhone("998950911017");
            admin.setStatus(ProfileStatus.ACTIVE);
            admin.setRole(ProfileRole.ADMIN);
            admin.setCreatedDate(LocalDateTime.now());
            int profile1 = profileRepository.createProfile(admin);
        }

    }

    public  void  initStudent(){
        String  login="studentjon";
        Profile profile = profileRepository.getByLogin("studentjon");
        if (profile==null){
            Profile student=new Profile();
            student.setName("Student");
            student.setSurname("Studentov");
            student.setLogin(login);
            student.setPassword(MD5Util.encode("12345"));
            student.setPhone("998950911018");
            student.setStatus(ProfileStatus.ACTIVE);
            student.setRole(ProfileRole.STUDENT);
            student.setCreatedDate(LocalDateTime.now());
            int profile1 = profileRepository.createProfile(student);
        }

    }

}
