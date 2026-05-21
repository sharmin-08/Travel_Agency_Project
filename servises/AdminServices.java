package bd.edu.seu.finalproject.servises;

import bd.edu.seu.finalproject.models.*;
import bd.edu.seu.finalproject.utils.ConnectionSingleTone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminServices {

    public void add(TravelPackage travelPackage) {
        try {

            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "INSERT INTO PACKAGE (id, packageName, destination, duration, transportation, price, maxPerson) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setInt(1, travelPackage.getId());
            preparedStatement.setString(2, travelPackage.getPackageName());
            preparedStatement.setString(3, travelPackage.getDestination());
            preparedStatement.setInt(4, travelPackage.getDuration());
            preparedStatement.setString(5, travelPackage.getTransportation());
            preparedStatement.setDouble(6, travelPackage.getPrice());
            preparedStatement.setInt(7, travelPackage.getMaxPerson());

            preparedStatement.execute();


        } catch (SQLException e) {
            System.out.println("Failed to add package");
            e.printStackTrace();
        }
    }

    public List<TravelPackage> allPackage() {
        List<TravelPackage> packageList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM PACKAGE";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String packageName = resultSet.getString("packageName");
                String destination = resultSet.getString("destination");
                int duration = resultSet.getInt("duration");
                String transportation = resultSet.getString("transportation");
                String price = resultSet.getString("price");
                int maxPerson = resultSet.getInt("maxPerson");

                packageList.add(new TravelPackage(id, packageName, destination, duration,
                        Double.parseDouble(price), maxPerson, transportation));
            }

        } catch (SQLException e) {
            System.out.println("Failed to connect");
            e.printStackTrace();
            return null;
        }

        return packageList;
    }

    public int getTotalPackageCount() {
        int total = 0;
        try {
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM PACKAGE";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                total++;
            }

        } catch (SQLException e) {
            System.out.println("Failed to connect");
            e.printStackTrace();
        }
        return total;
    }

    public void delete(int id) {
        try {
            Connection con = ConnectionSingleTone.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM package WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<CompanyInfo> getAllCompanyInfo() {
        ArrayList<CompanyInfo> companyList = new ArrayList<>();

        try {
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM companyinfo";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                CompanyInfo info = new CompanyInfo(

                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("phobe"),
                        resultSet.getString("address")
                );
                companyList.add(info);
            }
        } catch (SQLException e) {
            System.out.println("Failed to connect");
            e.printStackTrace();
            return null;
        }
        return companyList;
    }

    public List<Customer> getAllCustomersFromDB() {

        List<Customer> customerList = new ArrayList<>();


        try {
            Connection con = ConnectionSingleTone.getConnection();
            String query = "SELECT CONCAT(firstname, ' ', lastname) AS name, email, phone, address, nid FROM userInfo";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("nid")
                );
                customerList.add(customer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        return customerList;
    }

    public void deleteCustomerByName(String name) {


        try{ Connection con = ConnectionSingleTone.getConnection();
             String query = "DELETE FROM userInfo WHERE CONCAT(firstname, ' ', lastname) = ?";
             PreparedStatement pst = con.prepareStatement(query);
             pst.setString(1,name);
            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCompanyInfo(String name, String email, String phone, String address) {
        String updateQuery = "UPDATE companyinfo SET name=?, email=?, phobe=?, address=?";

        try  {
            Connection con = ConnectionSingleTone.getConnection();
            PreparedStatement pst = con.prepareStatement(updateQuery);

            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, phone);
            pst.setString(4, address);


            pst.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    public List<BookingInfo> getAllBookings() {

        List<BookingInfo> bookingList = new ArrayList<>();

        try {
            Connection connection = ConnectionSingleTone.getConnection();

            String sql = "SELECT * FROM bookinfo ";
            PreparedStatement ps = connection.prepareStatement(sql);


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

    public int getTotaBooking() {
        int total = 0;
        try {
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM bookinfo";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                total++;
            }

        } catch (SQLException e) {
            System.out.println("Failed to connect");
            e.printStackTrace();
        }
        return total;
    }
}
