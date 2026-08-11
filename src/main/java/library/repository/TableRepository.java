package library.repository;
import java.sql.*;

public class TableRepository {

    public  void  createTable(){
        String  profile="create table if not exists profile(" +
                "id serial primary key," +
                "name varchar(25) not null,"+
                "surname varchar(25) not null,"+
                "login varchar(25) not null unique,"+
                "password varchar(35) not null,"+
                "phone varchar(13) not null,"+
                "status varchar(10) not null,"+
                "role varchar(10) not null,"+
                "created_date timestamp not null default now()"+
                ")";
        executeSQL(profile);


        String  category="create table if not exists category(" +
                "id serial primary key," +
                "name varchar(25)  not null unique,"+
                "created_date timestamp not null default now(),"+
                "uchgan boolean default true"+
                ")";
        executeSQL(category);


        String  book="create table if not exists book(" +
                "id serial primary key," +
                "title varchar(25) not null ,"+
                "author varchar(25) not null,"+
                "category_id int  not null ,"+
                "publish_date date ,"+
                "available_day int ,"+
                "created_date timestamp  default now(),"+
                "uchgan boolean default true,"+
                "constraint fk_category_id  foreign key(category_id) references category(id)"+
                ")";

        executeSQL(book);



        String  studentsBook="create table if not exists students_book(" +
                "id serial primary key," +
                "profile_id int not null ," +
                "book_id int not null ," +
                "created_date timestamp  default now(),"+
                "returned_date timestamp  ,"+
                "status varchar(10)  not null,"+
                "deadline date ,"+
                "uchgan boolean default true,"+
                "constraint fk_studet_id  foreign key(profile_id) references profile(id),"+
                "constraint fk_book_id  foreign key(book_id) references book(id)"+
                ")";

        executeSQL(studentsBook);


    }



    public  void executeSQL(String sql){
        try {
            Connection connection= ConnectionRepository.getConnection();
            Statement statement = connection.createStatement();
            statement.executeUpdate(sql);
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
