package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.servises.AdminServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class AdminDashboardController implements Initializable {

    @FXML
    public Label activCustomerLabel;

    @FXML
    public Label monthlyIncomeLabel;

    @FXML
    public Label todatIncomLabel;

    @FXML
    public Label todayBookLabel;

    @FXML
    public void bookingAction(MouseEvent event) {

        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("allbooking.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 666, 441);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }
    }

    @FXML
    public  void customerAction(MouseEvent event) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("manage_customer.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 667, 442);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }

    }

    @FXML
    public void packageAction(MouseEvent event) {

        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("package.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 664, 557);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }

    }

    @FXML
    public void settingAction(MouseEvent event) {
        HelloApplication.sceneSwitch("settings");

    }

    @FXML
    public void singOutButton(ActionEvent event) {
        HelloApplication.sceneSwitch("login");

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        AdminServices adminServices = new AdminServices();


        int totalCustomers = 0;
        if (adminServices.getAllCustomersFromDB() != null) {
            totalCustomers = adminServices.getAllCustomersFromDB().size();
        }
        activCustomerLabel.setText(String.valueOf(totalCustomers));


        int totalBookings = adminServices.getTotaBooking();
        todayBookLabel.setText(String.valueOf(totalBookings));


        double monthlyIncome = 0;
        if (adminServices.getAllBookings() != null) {
            monthlyIncome = adminServices.getAllBookings().stream()
                    .mapToDouble(b -> {
                        double packagePrice = b.getPrice();
                        double acCost = b.getAcCount() * 1500;
                        return packagePrice + acCost;
                    })
                    .sum();
        }
        monthlyIncomeLabel.setText(String.format("%.1f", monthlyIncome));


        String today = java.time.LocalDate.now().toString();
        double todayIncome = 0;
        if (adminServices.getAllBookings() != null) {
            todayIncome = adminServices.getAllBookings().stream()
                    .filter(b -> b.getDate().equals(today))
                    .mapToDouble(b -> {
                        double packagePrice = b.getPrice();
                        double acCost = b.getAcCount() * 1500;
                        return packagePrice + acCost;
                    })
                    .sum();
        }
        todatIncomLabel.setText(String.format("%.1f", todayIncome));
    }

}
