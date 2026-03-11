package dao;

import java.sql.*;
import model.User;
import util.DBConnection;

public class UserDAO {
 public void register(User u){
     try{
         Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement("insert into users(name,email,password) values(?,?,?)");
         ps.setString(1,u.getName());
         ps.setString(2,u.getEmail());
         ps.setString(3,u.getPassword());
         ps.executeUpdate();
     }catch(Exception e){e.printStackTrace();}
 }

 public User login(String email,String password){
     try{
         Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement("select * from users where email=? and password=?");
         ps.setString(1,email);
         ps.setString(2,password);
         ResultSet rs = ps.executeQuery();
         if(rs.next()){
             User u = new User();
             u.setId(rs.getInt("id"));
             u.setName(rs.getString("name"));
             u.setEmail(email);
             return u;
         }
     }catch(Exception e){e.printStackTrace();}
     return null;
 }
}
