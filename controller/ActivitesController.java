package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.Activities;
import bd.edu.seu.finalproject.models.TravelPackage;
import bd.edu.seu.finalproject.servises.AdminServices;
import javafx.beans.property.SimpleIntegerProperty;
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
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class ActivitesController implements Initializable{

    @FXML
    public TableColumn<Activities, String> activitiesColumn;

    @FXML
    public TableColumn<Activities, Number> idColumn;

    @FXML
    public TableColumn<Activities, String> nameColumn;

    @FXML
    public TextField searchField;

    @FXML
    public TableView<Activities> tableView;

    public static ObservableList<Activities> activitiesObservableList= FXCollections.observableArrayList();

    @FXML
    public void backButoon(ActionEvent event) {

        if(HelloApplication.correntUser==null)
        {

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
        else
        {
            try{
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("viewpackage.fxml"));
                Scene scene = new Scene(fxmlLoader.load(), 666, 531);
                stage.setScene(scene);
            } catch(IOException e)
            {
                IO.println("Faield to switch");
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void searchAction(KeyEvent event) {

        String text = searchField.getText();
        List<Activities> filterList = new ArrayList<>();



        for (Activities activities : activitiesObservableList) {
            if (activities.getPackageName().toLowerCase().startsWith(text.toLowerCase())) {
                filterList.add(activities);
            }
        }

     activitiesObservableList.clear();
      activitiesObservableList.addAll(filterList);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        idColumn.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getPackageId())
        );

        nameColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getPackageName())
        );

        activitiesColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getActivities())
        );


                activitiesObservableList.addAll(

                        new Activities(
                                101, "Sajek Adventure",
                                "Sunrise & sunset view, Sajek valley, Konglak hill\n" +
                                        "Hotel: Runmoy Resort (2 nights); Local sightseeing"
                        ),

                        new Activities(
                                102, "Bandarban Explorer",
                                "Nilgiri, Nilachal, Boga Lake, Chimbuk hill\n" +
                                        "Hotel: Hill View Resort (3 nights); Tribal area visit"
                        ),

                        new Activities(
                                103, "Coxsbazar Beach Fun",
                                "Sea beach, Inani beach, Himchari, Laboni point\n" +
                                        "Hotel: Sea Pearl Hotel (4 nights); Beach activities"
                        ),

                        new Activities(
                                104, "Sylhet Tea Tour",
                                "Tea garden visit, Ratargul swamp forest, Jaflong\n" +
                                        "Hotel: Noorjahan Grand (1 night); Nature sightseeing"
                        ),

                        new Activities(
                                105, "Srimangal Journey",
                                "Lawachara forest, Tea estate, Madhabpur lake\n" +
                                        "Hotel: Grand Sultan Resort (2 nights); Eco tour"
                        )
        );

        tableView.setItems(activitiesObservableList);
    }
}
