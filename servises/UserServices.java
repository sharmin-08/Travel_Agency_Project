package bd.edu.seu.finalproject.servises;

import bd.edu.seu.finalproject.models.*;
import bd.edu.seu.finalproject.utils.ConnectionSingleTone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserServices {

    public void addUser(String email, String pass) {
        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "INSERT INTO USER VALUES(?,?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,email);
            preparedStatement.setString(2, pass);


            preparedStatement.execute();



        }catch(SQLException e)
        {
            IO.println("Failed to conect");
            e.printStackTrace();
        }
    }


    public User login(String email, String password) {


        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM USER WHERE email=? AND password =?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, email);
            preparedStatement.setString(2,password);

            ResultSet resultSet = preparedStatement.executeQuery();
            if(!resultSet.next())
            {
                return null;
            }

            String mail = resultSet.getString("email");
            String pass = resultSet.getString("password");
            return new User(mail, pass);



        }catch(SQLException e)
        {
            IO.println("Failed to conect");
            e.printStackTrace();
            return null;

        }

    }

    public void addUserInfo(String firstName , String lastName, String email, String phone , String address,
                        String nid , String contact )
    {
        try {
            Connection connection = ConnectionSingleTone.getConnection();

            String sql = "INSERT INTO userinfo VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, nid);
            ps.setString(6, address);
            ps.setString(7, contact);

            ps.executeUpdate();



        } catch (SQLException e) {
            e.printStackTrace();


        }
    }

    public UserInfo getUserInfo(String email) {
        try {
            Connection conn = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM userinfo WHERE email=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,email);

            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return new UserInfo(
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("nid"),
                        rs.getString("address"),
                        rs.getString("contact")

                );
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    public void updateUserInfo(String firstName, String lastName, String email,
                               String phone, String nid, String address, String contact) {

        try {
            Connection connection = ConnectionSingleTone.getConnection();

            String sql = "UPDATE userinfo SET firstname=?, lastname=?, phone=?, nid=?, address=?, contact=? WHERE email=?";

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, phone);
            ps.setString(4, nid);
            ps.setString(5, address);
            ps.setString(6, contact);
            ps.setString(7, email);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void bookPackage(String email, TravelPackage tp,int person, int ac) {

        try {
            Connection connection = ConnectionSingleTone.getConnection();

            String sql = "INSERT INTO bookinfo VALUES(?,?,?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, String.valueOf(tp.getId()));
            ps.setString(3, tp.getPackageName());
            ps.setString(4, java.time.LocalDate.now().toString());
            ps.setDouble(5, tp.getPrice());
            ps.setInt(6,person);
            ps.setInt(7,ac);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<BookingInfo> getCurrentUserBookings() {

        List<BookingInfo> bookingList = new ArrayList<>();

        try {
            Connection connection = ConnectionSingleTone.getConnection();

            String sql = "SELECT * FROM bookinfo WHERE email = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, UserSession.getEmail());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                BookingInfo booking = new BookingInfo(
                        rs.getString("email"),
                        rs.getInt("packageid"),
                        rs.getString("packagename"),
                        rs.getString("date"),
                        rs.getDouble("price"),
                        rs.getInt("person_count"),
                        rs.getInt("ac_person")
                );
                bookingList.add(booking);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        return bookingList;
    }

    public void cancelBooking(String email, int packageId, String date) {

        try {
            Connection con = ConnectionSingleTone.getConnection();

            String sql =
                    "DELETE FROM bookinfo WHERE email=? AND packageid=? AND date=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setInt(2, packageId);
            ps.setString(3, date);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public int getTotalTripCount(String email) {

        int count = 0;

        try {
            Connection con = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM bookinfo WHERE email=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();
           while (rs.next())
           {
               count++;
           }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    public double getTotalSpent(String email) {

        double total = 0;

        try {
            Connection con = ConnectionSingleTone.getConnection();

            String sql = "SELECT price, person_count, ac_person FROM bookinfo WHERE email=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                double price = rs.getDouble("price");
                int person = rs.getInt("person_count");
                int ac = rs.getInt("ac_person");

                double packageCost = price ;
                double acCost = ac * 1500;

                total += packageCost + acCost;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }



}
