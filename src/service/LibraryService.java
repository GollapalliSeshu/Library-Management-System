package service;
import database.DBConnection;
import java.sql.*;
public class LibraryService {
    public void addBook(String title, String author, int quantity){
        try(Connection con = DBConnection.getConnection()){
            String sql = "INSERT INTO books(title, author, quantity) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, quantity);
            ps.executeUpdate();
            System.out.println("Book Added Successfully");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public void viewBooks(){
        try(Connection con = DBConnection.getConnection()){
            String sql = "SELECT * FROM books";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                System.out.println(rs.getInt("id") + " | " + rs.getString("title")+" | "+rs.getString("author")+" | "+rs.getInt("quantity"));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
