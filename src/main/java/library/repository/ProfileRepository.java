package library.repository;

import library.entity.Book;
import library.entity.Profile;
import library.entity.Profile;
import library.enums.ProfileRole;
import library.enums.ProfileStatus;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

public class ProfileRepository {



    public Profile getByLogin(String  login){
        Connection connection=null;
        try {
            connection= ConnectionRepository.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select  * from  profile where login=?");
            preparedStatement.setString(1,login);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Profile profile=new Profile();
                profile.setId(resultSet.getInt("id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPassword(resultSet.getString("password"));
                profile.setPhone(resultSet.getString("phone"));
                profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                connection.close();
                return profile;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (connection!=null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return null;
    }

    public Profile getById(Integer  id){
        Connection connection=null;
        try {
            connection= ConnectionRepository.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select  * from  profile where id=?");
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Profile profile=new Profile();
                profile.setId(resultSet.getInt("id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPassword(resultSet.getString("password"));
                profile.setPhone(resultSet.getString("phone"));
                profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                connection.close();
                return profile;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (connection!=null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return null;
    }


    public  int  createProfile(Profile profile){
        Connection connection= ConnectionRepository.getConnection();
        try {
            String  sql="insert into profile(name,surname,login,password,phone,status,role,created_date) values(?,?,?,?,?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,profile.getName());
            preparedStatement.setString(2,profile.getSurname());
            preparedStatement.setString(3,profile.getLogin());
            preparedStatement.setString(4,profile.getPassword());
            preparedStatement.setString(5,profile.getPhone());
            preparedStatement.setString(6,profile.getStatus().name());
            preparedStatement.setString(7,profile.getRole().name());
            preparedStatement.setTimestamp(8,java.sql.Timestamp.valueOf(profile.getCreatedDate()));
            int i = preparedStatement.executeUpdate();
            return i;
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (connection!=null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return 0;
    }


    public List<Profile> getAll(ProfileRole... roles){

        StringBuilder builder=new StringBuilder();
        int count=0;
        for (ProfileRole role : roles) {
            builder.append("'");
            builder.append(role.name());
            builder.append("'");
            if (roles.length-1==count){
                builder.append(",");
            }
            count++;
        }

        Connection connection= ConnectionRepository.getConnection();
        List<Profile> profileList=new LinkedList<>();
        try {
            String sql="select * from profile where role in (%s) order by created_date;";
            sql=String.format(sql,builder.toString());
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                Profile profile=new Profile();
                profile.setId(resultSet.getInt("id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPassword(resultSet.getString("password"));
                profile.setPhone(resultSet.getString("phone"));
                profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                profileList.add(profile);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (connection!=null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return profileList;
    }


    public List<Profile> search(String query,ProfileRole... roles){
        Connection connection= ConnectionRepository.getConnection();
        List<Profile> profileList=new LinkedList<>();
        try {
            String  sql="select * from profile where  role = ANY (?) and (lower(name) like ? or lower(surname)  like ? or lower(login) like ? or lower(phone)  like ?) ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            String param= "%"+query.toLowerCase()+"%";
            preparedStatement.setArray(1,connection.createArrayOf("VARCHAR",profileList.toArray()));
            preparedStatement.setString(2,param);
            preparedStatement.setString(3,param);
            preparedStatement.setString(4,param);
            preparedStatement.setString(5,param);

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Profile profile=new Profile();
                profile.setId(resultSet.getInt("id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPassword(resultSet.getString("password"));
                profile.setPhone(resultSet.getString("phone"));
                profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                profileList.add(profile);
            }


        }catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (connection!=null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return profileList;
    }


    public  int  updateStatus(Integer id,ProfileStatus status){
        Connection connection= ConnectionRepository.getConnection();
        try {
            String  sql="update profile set  status=? where id=?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,status.name());
            preparedStatement.setInt(2,id);
            int i = preparedStatement.executeUpdate();
            return i;
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (connection!=null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return 0;
    }

}
