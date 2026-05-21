package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.TravelPackage;
import bd.edu.seu.finalproject.servises.AdminServices;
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
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class PackageController  implements Initializable {

    @FXML
    public TableColumn<TravelPackage, String> destinationColumn;

    @FXML
    public  TableColumn<TravelPackage, Number> durationColumn;

    @FXML
    public  TableColumn<TravelPackage, Number> idcolumn;

    @FXML
    public  TableColumn<TravelPackage, String> packageNameColumn;

    @FXML
    public  TableColumn<TravelPackage, Number> personColumn;

    @FXML
    public  TableColumn<TravelPackage, Number> priceColumn;

    @FXML
    public  TextField searchTextField;

    @FXML
    public  TableView<TravelPackage> tableview;

    @FXML
    public  Label totalBookingLabel;

    @FXML
    public  Label totalPackageLabel;


    @FXML
    public TableColumn<TravelPackage, String> transportationColumn;

    public static ObservableList<TravelPackage> packageObservableList = FXCollections.observableArrayList();
    @FXML
    public  void activitiesButton(ActionEvent event) {
    HelloApplication.sceneSwitch("activities");
    }

    @FXML
    void searchAction(KeyEvent event) {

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

    @FXML
    public void addPackage(ActionEvent event) {
     HelloApplication.sceneSwitch("addpackage");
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
    public void deleteButton(ActionEvent event) {

        TravelPackage selected = tableview.getSelectionModel().getSelectedItem();

        if (selected == null) {
            System.out.println("No package selected");
            return;
        }

        AdminServices adminServices = new AdminServices();
        adminServices.delete(selected.getId());

        packageObservableList.remove(selected);
        totalPackageLabel.setText(String.valueOf(packageObservableList.size()));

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
