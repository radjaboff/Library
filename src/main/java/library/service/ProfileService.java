package library.service;

import library.entity.Profile;
import library.enums.ProfileRole;
import library.enums.ProfileStatus;
import library.utils.MD5Util;
import library.utils.ProfileUtil;

import java.time.LocalDateTime;
import java.util.List;

import static library.container.ComponentContainer.*;

public class ProfileService {
    public void addProfile(Profile profile) {

        if (!ProfileUtil.isValid(profile)) {
            System.out.println("Profile invalid");
            return;
        }

        Profile byLogin = profileRepository.getByLogin(profile.getLogin());
        if (byLogin!=null){
            System.out.println("Login exist");
            return;
        }

        profile.setPassword(MD5Util.encode(profile.getPassword()));
        profile.setCreatedDate(LocalDateTime.now());
        profile.setStatus(ProfileStatus.ACTIVE);

        int i = profileRepository.createProfile(profile);
        if (i == 1) {
            System.out.println("Profile saved");
        }
    }

    public  void  studentList(){
        List<Profile> allProfile = profileRepository.getAll(ProfileRole.STUDENT);
        for (Profile profile : allProfile) {
            System.out.println(profile);
        }
    }


    public void getAllProfile() {
        List<Profile> allProfile = profileRepository.getAll(ProfileRole.ADMIN,ProfileRole.STAFF);
        for (Profile profile : allProfile) {
            System.out.println(profile);
        }
    }


    public  void  search(String  query,ProfileRole... roles){
        Profile profile = null;

        if (ProfileUtil.isOnlyNumber(query)){
             profile = profileRepository.getById(Integer.valueOf(query));
        }

        List<Profile> profileList = profileRepository.search(query,roles);
        if (profile!=null){
            profileList.add(profile);
        }
        profileList.forEach(System.out::println);

    }


    public void changeStatus(int id) {
        Profile profile = profileRepository.getById(id);
        if (profile==null){
            System.out.println("Profile not found");
            return;
        }
        int i;
        if (profile.getStatus()==ProfileStatus.ACTIVE){
            i = profileRepository.updateStatus(id, ProfileStatus.BLOCK);
        }else {
             i = profileRepository.updateStatus(id, ProfileStatus.ACTIVE);
        }
        if (i==1){
            System.out.println("Status changed");
        }
    }

    public void changeStudentStatus(int id,ProfileStatus status) {
        Profile profile = profileRepository.getById(id);
        if (profile==null){
            System.out.println("Profile not found");
            return;
        }
        if (profile.getRole()!=ProfileRole.STUDENT){
            System.out.println("Only student can be blocked");
            return;
        }
        int i= profileRepository.updateStatus(id,status);
        if (i==1){
            System.out.println("Status changed");
        }else {
            System.out.println("Status not changed");
        }
    }
}
