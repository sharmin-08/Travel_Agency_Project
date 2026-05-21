package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.TravelPackage;
import bd.edu.seu.finalproject.models.UserInfo;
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
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ViewPackageController implements Initializable {

    @FXML
    public TableColumn<TravelPackage, String> destinationColumn;

    @FXML
    public TableColumn<TravelPackage, Number> durationColumn;

    @FXML
    public TableColumn<TravelPackage, Number> idcolumn;

    @FXML
    public TableColumn<TravelPackage, String> packageNameColumn;

    @FXML
    public TableColumn<TravelPackage, Number> personColumn;

    @FXML
    public TableColumn<TravelPackage, Number> priceColumn;

    @FXML
    public TextField searchTextField;

    @FXML
    public TableView<TravelPackage> tableview;

    @FXML
    public Label totalPackageLabel;

    @FXML
    public Label bookMessageLabel;

    @FXML
    public TextField acCountField;

    @FXML
    public TextField totalpersonField;

    @FXML
    public Label acLabel;

    @FXML
    public Label personLabel;

    @FXML
    public TableColumn<TravelPackage, String> transportationColumn;
    public static ObservableList<TravelPackage> packageObservableList = FXCollections.observableArrayList();

    @FXML
    public void activitiesButton(ActionEvent event) {
        HelloApplication.sceneSwitch("activities");
    }

    @FXML
   public void BookedButton(ActionEvent event) {

        TravelPackage selectedPackage =
                tableview.getSelectionModel().getSelectedItem();

    String personCount =totalpersonField.getText().trim();
    String acCount = acCountField.getText().trim();
    if(personCount.isEmpty())
    {
        personLabel.setTextFill(Color.RED);
        personLabel.setText("Fill up this field");
        return;
    }
    if(acCount.isEmpty())
    {
        acLabel.setTextFill(Color.RED);
        acLabel.setText("Fill up tis field");
        return;
    }

    int totalperson = Integer.parseInt(personCount);
    int ac = Integer.parseInt(acCount);



        if (totalperson <= 0 || totalperson > selectedPackage.getMaxPerson()) {
            bookMessageLabel.setTextFill(Color.RED);
            bookMessageLabel.setText("Invalid number of persons");
            return;
        }

        if (ac < 0 || ac > totalperson) {
            bookMessageLabel.setTextFill(Color.RED);
            bookMessageLabel.setText("Invalid ac count");
            return;
        }

        if (selectedPackage == null) {
            bookMessageLabel.setTextFill(javafx.scene.paint.Color.RED);
            bookMessageLabel.setText("Please select a package first");
            return;
        }

        UserServices userServices = new UserServices();

        UserInfo info = userServices.getUserInfo(UserSession.getEmail());


        if (info == null) {
            bookMessageLabel.setTextFill(javafx.scene.paint.Color.RED);
            bookMessageLabel.setText(
                    "Please complete your profile before booking"
            );
            return;
        }

        userServices.bookPackage(
                UserSession.getEmail(),
                selectedPackage,totalperson,ac
        );


        bookMessageLabel.setTextFill(javafx.scene.paint.Color.GREEN);
        bookMessageLabel.setText("Package booked successfully ✔");
        personLabel.setText("");
        acLabel.setText("");
    }


    @FXML
    public void backButton(ActionEvent event) {
        HelloApplication.sceneSwitch("customer_dashboard");

    }

    @FXML
    public void searchAction(KeyEvent event) {

        String text = searchTextField.getText();
        List<TravelPackage> filterList = new ArrayList<>();

        AdminServices packageService = new AdminServices();
        List<TravelPackage> allPackages = packageService.allPackage();

        for (TravelPackage travelPackage : allPackages) {
            if (travelPackage.getPackageName().toLowerCase().startsWith(text.toLowerCase())) {
                filterList.add(travelPackage);
            }
        }

        packageObservableList.clear();
        packageObservableList.addAll(filterList);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        idcolumn.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getId()));

        packageNameColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getPackageName()));

        destinationColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getDestination()));

        durationColumn.setCellValueFactory(cellData ->
                new SimpleIntegerProperty((cellData.getValue().getDuration())
                ));

        priceColumn.setCellValueFactory(cellData ->
                new SimpleDoubleProperty(cellData.getValue().getPrice()));

        personColumn.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getMaxPerson()));

        transportationColumn.setCellValueFactory(cellData->
                new SimpleStringProperty(cellData.getValue().getTransportation()));

        packageObservableList.clear();
        AdminServices adminServices = new AdminServices();
        List<TravelPackage> packageList = adminServices.allPackage();

        packageObservableList.addAll(packageList);

        tableview.setItems(packageObservableList);

        AdminServices adminServices1 = new AdminServices();
        int total = adminServices1.getTotalPackageCount();
        totalPackageLabel.setText(total+"");

    }
}
