package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.Customer;
import bd.edu.seu.finalproject.servises.AdminServices;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class CustomerController  implements Initializable {


    @FXML
    public TableColumn<Customer, String> addressColumn;

    @FXML
    public TableColumn<Customer, String> emailColumn;

    @FXML
    public TableColumn<Customer, String> nameColumn;

    @FXML
    public TableColumn<Customer, String> nidColumn;


    @FXML
    public TableColumn<Customer, String> phoneColumn;

    @FXML
    public TextField searchField;

    @FXML
    public TableView<Customer> tableView;

    public static ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();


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
    public void deleteCustomer(ActionEvent event) {

        Customer selectedCustomer = tableView.getSelectionModel().getSelectedItem();

        if (selectedCustomer == null) {
            System.out.println("Please select a customer to delete.");
            return;
        }

        AdminServices adminServices = new AdminServices();
        adminServices.deleteCustomerByName(selectedCustomer.getName());

        customerObservableList.remove(selectedCustomer);
        tableView.refresh();
    }

    @FXML
    void searchAction(KeyEvent event) {
        String searchText = searchField.getText().toLowerCase().trim();


        ObservableList<Customer> filteredList = FXCollections.observableArrayList();

        for (Customer c : customerObservableList) {
            if (c.getName().toLowerCase().contains(searchText)) {
                filteredList.add(c);
            }
        }

        tableView.setItems(filteredList);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getName())
        );

        emailColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEmail())
        );

        phoneColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPhone())
        );

        addressColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getAddress())
        );

        nidColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNid())
        );
        customerObservableList.clear();
        AdminServices adminServices = new AdminServices();
        List<Customer> listFromDB = adminServices.getAllCustomersFromDB();
        customerObservableList.addAll(listFromDB);
        tableView.setItems(customerObservableList);
    }
}
