package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.BookingInfo;
import bd.edu.seu.finalproject.models.UserSession;
import bd.edu.seu.finalproject.servises.AdminServices;
import bd.edu.seu.finalproject.servises.UserServices;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class BookingController implements Initializable {

    @FXML
    public TableColumn<BookingInfo, Number> acColumn;

    @FXML
    public Label bookingLabel;

    @FXML
    public Label bookMessageLabel;

    @FXML
    public TableColumn<BookingInfo, String> dateColumn;

    @FXML
    public TableColumn<BookingInfo, String> emailColumn;

    @FXML
    public TableColumn<BookingInfo, Number> idcolumn;

    @FXML
    public TableColumn<BookingInfo, String> packageNameColumn;

    @FXML
    public TableColumn<BookingInfo, Number> personColumn;

    @FXML
    public TableColumn<BookingInfo, Number> priceColumn;

    @FXML
    public TextField searchTextField;
    @FXML
    public Label totalBookLabel;

    @FXML
    public TableView<BookingInfo> tableView;

    public static ObservableList<BookingInfo> bookingInfoObservableList = FXCollections.observableArrayList();


    @FXML
    public void searchAction(KeyEvent event) {

        String text = searchTextField.getText().toLowerCase();

        List<BookingInfo> filterList = new ArrayList<>();

        for (BookingInfo booking : bookingInfoObservableList) {
            if (booking.getPackageName().toLowerCase().startsWith(text)) {
                filterList.add(booking);
            }
        }

        tableView.getItems().clear();
        tableView.getItems().addAll(filterList);


    }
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
    public void cancelButton(ActionEvent event) {
        bookMessageLabel.setText("");

        BookingInfo selected =
                tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            bookMessageLabel.setText("Please select a booking first");
            bookMessageLabel.setStyle("-fx-text-fill: red;");
            return;
        }




        AdminServices userServices = new AdminServices();
        userServices.cancelBooking(
                selected.getEmail(),
                selected.getPackageId(),
                selected.getDate()
        );


        bookingInfoObservableList.remove(selected);

        bookMessageLabel.setText("Booking canceled successfully ✔");
        bookMessageLabel.setStyle("-fx-text-fill: green;");

        bookingInfoObservableList.remove(selected);

        if (bookingInfoObservableList.isEmpty()) {
            tableView.setVisible(false);
            bookingLabel.setVisible(true);
            bookingLabel.setText("No customer has booked any packages yet.");
        } else {
            tableView.refresh();
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        emailColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEmail()));

        idcolumn.setCellValueFactory(c ->
                new SimpleIntegerProperty(c.getValue().getPackageId()));

        packageNameColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getPackageName()));

        dateColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getDate()));

        priceColumn.setCellValueFactory(c ->
                new SimpleDoubleProperty(c.getValue().getPrice()));

        personColumn.setCellValueFactory(c ->
                new SimpleIntegerProperty(c.getValue().getPerson()));

        acColumn.setCellValueFactory(c ->
                new SimpleIntegerProperty(c.getValue().getAcCount()));

        bookingInfoObservableList.clear();

      AdminServices adminServices = new AdminServices();
      int totalbook = adminServices.getTotaBooking();



        String email = UserSession.getEmail();

        bookingInfoObservableList.addAll(
                adminServices.getAllBookings()
        );

        if (bookingInfoObservableList.isEmpty()) {
            tableView.setVisible(false);
            bookingLabel.setVisible(true);
            bookingLabel.setText("No customer has booked any packages yet.");
            totalBookLabel.setText("0");
        } else {
            bookingLabel.setVisible(false);
            tableView.setVisible(true);
            tableView.setItems(bookingInfoObservableList);
            totalBookLabel.setText(totalbook+"");
        }

    }
}
