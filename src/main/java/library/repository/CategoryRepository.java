package library.repository;

import library.entity.Category;
import library.entity.Profile;
import library.enums.ProfileRole;
import library.enums.ProfileStatus;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

public class CategoryRepository {


    public Category getBYName(String  name){
        Connection connection=null;
        try {
            connection=ConnectionRepository.getConnection();
            PreparedStatement preparedStatement= connection.prepareStatement("select * from category where name=?");
            preparedStatement.setString(1,name);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Category category=new Category();
                category.setId(resultSet.getInt("id"));
                category.setName(resultSet.getString("name"));
                category.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                category.setUchgan(resultSet.getBoolean("uchgan"));
                return category;
            }
            connection.close();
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
        return  null;
    }

    public int saveCategory(Category category) {
        Connection connection= ConnectionRepository.getConnection();
        try {
            String  sql="insert into category(name,created_date,uchgan) values(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,category.getName());
            preparedStatement.setTimestamp(2,Timestamp.valueOf(category.getCreatedDate()));
            preparedStatement.setBoolean(3, category.isUchgan());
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

    public List<Category> getAllCategory(){
        Connection connection= ConnectionRepository.getConnection();
        List<Category> categoryList=new LinkedList<>();
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from category where uchgan=true");
            while (resultSet.next()){
                Category category=new Category();
                category.setId(resultSet.getInt("id"));
                category.setName(resultSet.getString("name"));
                category.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                category.setUchgan(resultSet.getBoolean("uchgan"));
                categoryList.add(category);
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
        return categoryList;
    }


    public int deleteCategory(int id) {
        Connection connection= ConnectionRepository.getConnection();
        try {
            Statement statement = connection.createStatement();
            int i = statement.executeUpdate("update  category set uchgan=false where id=" + id);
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

    public  Category getById(int id){
        Connection connection=null;
        try {
            connection=ConnectionRepository.getConnection();
            PreparedStatement preparedStatement= connection.prepareStatement("select * from category where id=?");
           preparedStatement.setInt(1,id);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Category category=new Category();
                category.setId(resultSet.getInt("id"));
                category.setName(resultSet.getString("name"));
                category.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                category.setUchgan(resultSet.getBoolean("uchgan"));
                return category;
            }
            connection.close();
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
        return  null;
    }
}
