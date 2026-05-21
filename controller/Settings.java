package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.CompanyInfo;
import bd.edu.seu.finalproject.servises.AdminServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class Settings implements Initializable {
    @FXML
    public TextField PhoneField;

    @FXML
    public TextField addressField;

    @FXML
    public TextField emailField;

    @FXML
    public TextField nameField;

    @FXML
    public void backButton(ActionEvent event) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("admin_dashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 632, 479);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }
    }

    @FXML
    public void saveButton(ActionEvent event) {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = PhoneField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            System.out.println("Please fill all fields!");
            return;
        }

        AdminServices adminServices = new AdminServices();
         adminServices.updateCompanyInfo(name, email, phone, address);


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        AdminServices adminServices = new AdminServices();
        List<CompanyInfo> list = adminServices.getAllCompanyInfo();

        if (!list.isEmpty()) {
            CompanyInfo info = list.get(0);
            nameField.setText(info.getName());
            emailField.setText(info.getEmail());
            PhoneField.setText(info.getPhone());
            addressField.setText(info.getAddress());
        }
    }
}
