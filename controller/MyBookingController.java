package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.BookingInfo;
import bd.edu.seu.finalproject.models.UserSession;
import bd.edu.seu.finalproject.servises.UserServices;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MyBookingController implements Initializable {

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
        HelloApplication.sceneSwitch("customer_dashboard");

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


        LocalDate bookingDate = LocalDate.parse(selected.getDate());
        LocalDate today = LocalDate.now();

        long daysBetween = ChronoUnit.DAYS.between(bookingDate, today);

        if (daysBetween > 3) {
            bookMessageLabel.setText("Bookings cannot be canceled after 3 days");
            bookMessageLabel.setStyle("-fx-text-fill: red;");
            return;
        }


        UserServices userServices = new UserServices();
        userServices.cancelBooking(
                selected.getEmail(),
                selected.getPackageId(),
                selected.getDate()
        );


        bookingInfoObservableList.remove(selected);

        bookMessageLabel.setText("Booking canceled successfully ✔");
        bookMessageLabel.setStyle("-fx-text-fill: green;");

        if (bookingInfoObservableList.isEmpty()) {
            tableView.setVisible(false);
            bookingLabel.setVisible(true);
            bookingLabel.setText("You have not booked any package yet.");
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

        UserServices userServices = new UserServices();


        String email = UserSession.getEmail();

        bookingInfoObservableList.addAll(
                userServices.getCurrentUserBookings()
        );

        if (bookingInfoObservableList.isEmpty()) {
            tableView.setVisible(false);
            bookingLabel.setVisible(true);
            bookingLabel.setText("You have not booked any package yet.");
        } else {
            bookingLabel.setVisible(false);
            tableView.setVisible(true);
            tableView.setItems(bookingInfoObservableList);
        }

    }
}
