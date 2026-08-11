package library.repository;

import library.entity.Book;
import library.entity.Category;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

public class BookRepository {

    public int saveBook(Book book) {
        Connection connection= ConnectionRepository.getConnection();
        try {
            String  sql="insert into book(title,author,category_id,publish_date,available_day,created_date,uchgan) values(?,?,?,?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,book.getTitle());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setInt(3,book.getCategoryId());
            preparedStatement.setDate(4, Date.valueOf(book.getPublish_date()));
            preparedStatement.setInt(5,book.getAvailableDay());
            preparedStatement.setTimestamp(6,Timestamp.valueOf(book.getCreated_date()));
            preparedStatement.setBoolean(7, book.isUchgan());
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

    public List<Book> getAllBook(){
        Connection connection= ConnectionRepository.getConnection();
        List<Book> bookList=new LinkedList<>();
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select b.id,b.title,b.author,b.publish_date,b.available_day,b.created_date,b.category_id,c.name as category_name from book as b inner join category as c  on   c.id=b.category_id  where b.uchgan=true order by b.id;");
            while (resultSet.next()){
                Book book=new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryId(resultSet.getInt("category_id"));
                book.setPublish_date(resultSet.getDate("publish_date").toLocalDate());
                book.setAvailableDay(resultSet.getInt("available_day"));
                book.setCreated_date(resultSet.getTimestamp("created_date").toLocalDateTime());
                book.setCategory_name(resultSet.getString("category_name"));
                bookList.add(book);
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
        return bookList;
    }


    public  List<Book> search(String query){
        Connection connection= ConnectionRepository.getConnection();
        List<Book> bookList=new LinkedList<>();
        try {
            String  sql="select b.* as category_name from book as b inner join category as c  on   c.id=b.category_id  where  lower(title) like ?  or lower(author) like ?  and  b.uchgan=true order by b.id;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            String title=query.toLowerCase();
            preparedStatement.setString(1,"%"+title+"%");
            preparedStatement.setString(2,"%"+title+"%");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Book book=new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryId(resultSet.getInt("category_id"));
                book.setPublish_date(resultSet.getDate("publish_date").toLocalDate());
                book.setAvailableDay(resultSet.getInt("available_day"));
                book.setCreated_date(resultSet.getTimestamp("created_date").toLocalDateTime());
                book.setCategory_name(resultSet.getString("category_name"));
                bookList.add(book);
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
        return bookList;
    }

    public int deleteBook(int id) {
        Connection connection= ConnectionRepository.getConnection();
        try {
            Statement statement = connection.createStatement();
            int i = statement.executeUpdate("update book set uchgan=false where id=" + id);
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

    public  Book getById(Integer byId){
        Connection connection=null;
        try {
            connection=ConnectionRepository.getConnection();
            PreparedStatement preparedStatement= connection.prepareStatement("select * from book where id=?");
            preparedStatement.setInt(1,byId);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Book book=new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryId(resultSet.getInt("category_id"));
                book.setPublish_date(resultSet.getDate("publish_date").toLocalDate());
                book.setAvailableDay(resultSet.getInt("available_day"));
                book.setCreated_date(resultSet.getTimestamp("created_date").toLocalDateTime());
                return book;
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


    public List<Book> getAllByCategoryID(Integer categoryId) {
        Connection connection= ConnectionRepository.getConnection();
        List<Book> bookList=new LinkedList<>();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("select b.id,b.title,b.author,b.category_id,c.name as categoryName from book as b inner join category as c  on   c.id=b.category_id  where b.uchgan=true and b.category_id=? order by b.id;");
            preparedStatement.setInt(1,categoryId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Book book=new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryId(resultSet.getInt("category_id"));
                book.setCategory_name(resultSet.getString("categoryName"));
                bookList.add(book);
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
        return bookList;


    }
}
