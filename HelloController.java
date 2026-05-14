package com.example.repulokgui;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HelloController {
    @FXML
    public ListView gyartokView;
    @FXML
    public ListView tipusokView;

    List<String> gyartok = new ArrayList<>();

    ObservableList<Repulo> repulok = FXCollections.observableArrayList();

    private FileChooser fc = new FileChooser();

    public void initialize(){
        fc.setInitialDirectory(new File("./"));
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV fájlok","*.csv"));
    }

    public void szures() {
        tipusokView.getItems().clear();
        int gyartoIndex = gyartokView.getSelectionModel().getSelectedIndex();
        String gyarto = gyartok.get(gyartoIndex);
        List<Repulo> keres = repulok.stream().filter(obj->obj.getTipus().toLowerCase().contains(gyarto.toLowerCase())).toList();
        keres.forEach((obj)->tipusokView.getItems().add(String.format("%s",obj.getTipus())));
    }

    public void onMegnyitasClick(ActionEvent actionEvent) {
        File fbe = fc.showOpenDialog(gyartokView.getScene().getWindow());
        gyartokView.getItems().clear();
        readData(fbe);
        System.out.println("beolvasott adat: " + repulok.size());
        gyartok = repulok.stream().map(obj->obj.getTipus().split(" ")[0]).distinct().sorted().toList();
        gyartok.forEach((obj) -> gyartokView.getItems().add(obj));
        System.out.println(gyartok.size());
        gyartokView.getSelectionModel().select(0);
        szures();
    }

    public void readData(File fbe){
        try(Scanner scanner = new Scanner(fbe)){
            scanner.nextLine();
            while (scanner.hasNextLine()){
                repulok.add(new Repulo(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void onKilepesClick(ActionEvent actionEvent) {
        Platform.exit();
    }

    public void onNevjegyClick(ActionEvent actionEvent) {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Névjegy");
        info.setHeaderText(null);
        info.setContentText("Repülők v1.0.0\n (C) Kandó");
        info.showAndWait();
    }
}
