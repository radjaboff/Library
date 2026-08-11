package library.repository;

import library.entity.Book;
import library.entity.Category;
import library.entity.Profile;
import library.entity.StudentBook;
import library.enums.StudentBookStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class StudentBookRepository {


    public int save(StudentBook studentBook) {
        Connection connection= ConnectionRepository.getConnection();
        try {
            String  sql="insert into student_book(student_id,book_id,created_date,status,deadline_date) values(?,?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, studentBook.getStudentId());
            preparedStatement.setInt(2, studentBook.getBookId());
            preparedStatement.setTimestamp(3,Timestamp.valueOf(studentBook.getCreatedDate()));
            preparedStatement.setString(4,studentBook.getStatus().name());
            preparedStatement.setDate(5, Date.valueOf(studentBook.getDeadline()));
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

    public List<StudentBook> studentBookOnHand(Integer studentId) {
        Connection connection= ConnectionRepository.getConnection();
        List<StudentBook> studentBookList=new LinkedList<>();
        try {
            String  sql="select sb.id,sb.created_date,b.id as book_id,b.title,b.author,b.available_day,b.category_id ,c.name,b.created_date,b  from student_book as sb inner join book as b on b.id=sb.book_id   inner join  category as c   on c.id=b.category_id  where status='TAKEN' and student_id=? ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, studentId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                StudentBook studentBook=new StudentBook();
                studentBook.setId(resultSet.getInt("id"));
                studentBook.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());

                Book book=new Book();
                book.setId(resultSet.getInt("book_id"));
                book.setAuthor(resultSet.getString("author"));
                book.setTitle(resultSet.getString("title"));
                book.setCategoryId(resultSet.getInt("category_id"));
                book.setAvailableDay(resultSet.getInt("available_day"));

                studentBook.setBook(book);

                Category category=new Category();
                category.setId(resultSet.getInt("category_id"));
                category.setName(resultSet.getString("name"));
                studentBook.setCategory(category);

                studentBookList.add(studentBook);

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
        return studentBookList;
    }

    public List<StudentBook> takenBookHistory(Integer studentId) {
        Connection connection= ConnectionRepository.getConnection();
        List<StudentBook> studentBookList=new LinkedList<>();
        try {
            String  sql="select sb.id,sb.created_date,sb.returned_date,b.id as book_id,b.title,b.author,b.available_day,b.category_id ,c.name,b.created_date,b  from student_book as sb inner join book as b on b.id=sb.book_id   inner join  category as c   on c.id=b.category_id  where student_id=?  order by  sb.created_date desc ;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, studentId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                StudentBook studentBook=new StudentBook();
                studentBook.setId(resultSet.getInt("id"));
                studentBook.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                Timestamp returnedDate = resultSet.getTimestamp("returned_date");
                if (returnedDate!=null){
                    studentBook.setReturnedDate(returnedDate.toLocalDateTime());
                }
                Book book=new Book();
                book.setId(resultSet.getInt("book_id"));
                book.setAuthor(resultSet.getString("author"));
                book.setTitle(resultSet.getString("title"));
                book.setCategoryId(resultSet.getInt("category_id"));
                /*book.setAvailableDay(resultSet.getInt("available_day"));*/

                studentBook.setBook(book);

                Category category=new Category();
                category.setId(resultSet.getInt("category_id"));
                category.setName(resultSet.getString("name"));
                studentBook.setCategory(category);

                studentBookList.add(studentBook);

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
        return studentBookList;
    }


    public StudentBook getStudentBook(Integer studentId,Integer bookId) {
        Connection connection= ConnectionRepository.getConnection();

        try {
            String  sql="select  * from  student_book where student_id=? and book_id=? and status='TAKEN' ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, bookId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                StudentBook studentBook=new StudentBook();
                studentBook.setId(resultSet.getInt("id"));
                studentBook.setStudentId(resultSet.getInt("student_id"));
                studentBook.setBookId(resultSet.getInt("book_id"));
                studentBook.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                studentBook.setDeadline(resultSet.getDate("deadline_date").toLocalDate());
                studentBook.setStatus(StudentBookStatus.valueOf(resultSet.getString("status")));

                return studentBook;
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
        return null;

    }


    public int returnedBook(Integer sbId) {
        Connection connection= ConnectionRepository.getConnection();

        try {
            String  sql="update  student_book set status='RETURNED',returned_date= current_date where id=? ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, sbId);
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


    public int returnedBook2(Integer sId, Integer bId) {
        Connection connection= ConnectionRepository.getConnection();

        try {
            String  sql="update  student_book set status='RETURNED',returned_date= now() where student_id=? and book_id=? and status='TAKEN' ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, sId);
            preparedStatement.setInt(2, bId);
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


    public  List<StudentBook> bookOnHand(){
        Connection connection= ConnectionRepository.getConnection();
        List<StudentBook> studentBookList=new LinkedList<>();
        try {
            String sql="select  b.id as book_id,b.title,b.author,b.category_id,b.available_day,c.id as category_id, c.name,sb.created_date,sb.deadline_date,p.id as p_id,p.name as p_name,p.surname as p_surname,p.phone from  students_book as sb inner join book as b  on b.id=sb.book_id inner join category as c on c.id=b.category_id inner join profile as p on p.id=sb.profile_id  where sb.status='TAKEN'; ";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                StudentBook studentBook=new StudentBook();

                studentBook.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                studentBook.setDeadline(resultSet.getDate("deadline_date").toLocalDate());
                studentBook.setReturnedDate(resultSet.getTimestamp("returned_date").toLocalDateTime());

                Book book=new Book();
                book.setId(resultSet.getInt("book_id"));
                book.setAuthor(resultSet.getString("author"));
                book.setTitle(resultSet.getString("title"));
                book.setCategoryId(resultSet.getInt("category_id"));

                studentBook.setBook(book);

                Category category=new Category();
                category.setId(resultSet.getInt("category_id"));
                category.setName(resultSet.getString("name"));
                studentBook.setCategory(category);

                Profile profile=new Profile();
                profile.setId(resultSet.getInt("p_id"));
                profile.setName(resultSet.getString("p_name"));
                profile.setSurname(resultSet.getString("p_surname"));
                profile.setPhone(resultSet.getString("phone"));
                studentBook.setProfile(profile);

                studentBookList.add(studentBook);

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
        return studentBookList;
    }


    public  List<StudentBook> bookHistory(Integer bId){
        Connection connection= ConnectionRepository.getConnection();
        List<StudentBook> studentBookList=new LinkedList<>();
        try {
            String sql="select  sb.created_date,sb.returned_date,p.id as p_id,p.name as p_name,p.surname as p_surname,p.phone from  students_book as sb   inner join profile as p on p.id=sb.profile_id where sb.book_id="+bId+"order by  sb.created_date desc;";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                StudentBook studentBook=new StudentBook();

                studentBook.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                Timestamp timestamp=resultSet.getTimestamp("returned_date");

                if (timestamp!=null ){
                    studentBook.setReturnedDate(timestamp.toLocalDateTime());
                }



                Profile profile=new Profile();
                profile.setId(resultSet.getInt("p_id"));
                profile.setName(resultSet.getString("p_name"));
                profile.setSurname(resultSet.getString("p_surname"));
                profile.setPhone(resultSet.getString("phone"));
                studentBook.setProfile(profile);

                studentBookList.add(studentBook);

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
        return studentBookList;
    }


    public List<StudentBook> bestBook() {
        Connection connection= ConnectionRepository.getConnection();
        List<StudentBook> studentBookList=new LinkedList<>();
        try {
            String sql="select b.id as book_id,b.title,c.id as category_id,c.name,temp_t.taken_count  from (select book_id,count(book_id) as taken_count from  students_book group by book_id  order by taken_count desc  limit 10) as temp_t inner join  book as b  on temp_t.book_id=b.id inner join  category as c  on b.category_id = c.id order by taken_count desc ;";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                StudentBook studentBook=new StudentBook();

                studentBook.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                studentBook.setTaken_count(resultSet.getInt("taken_count"));


                Book book=new Book();
                book.setId(resultSet.getInt("book_id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));

                studentBook.setBook(book);

                Category category=new Category();
                category.setId(resultSet.getInt("category_id"));
                category.setName(resultSet.getString("name"));
                studentBook.setCategory(category);


                studentBookList.add(studentBook);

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
        return studentBookList;

    }
}
