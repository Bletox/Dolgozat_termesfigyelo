/*
* File: TableController.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft I/N
* Date: 2026-05-24
* Github: https://github.com/Bletox/Dolgozat_termesfigyelo.git
* Licenc: MIT
*/

package com.example;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TableController {

    @FXML
    private Label buzaDuloLabel;

    @FXML
    private Label buzaOsszegLabel;

    @FXML
    private TableColumn<Termes, String> datumCol;

    @FXML
    private TableColumn<Termes, String> duloCol;

    @FXML
    private TableColumn<Termes, Integer> idCol;

    @FXML
    private TableColumn<Termes, Integer> mennyisegCol;

    @FXML
    private TableColumn<Termes, String> nevCol;

    @FXML
    private TableView<Termes> termesTable;

    @FXML
    void initialize() {

        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nevCol.setCellValueFactory(new PropertyValueFactory<>("nev"));
        duloCol.setCellValueFactory(new PropertyValueFactory<>("dulo"));
        mennyisegCol.setCellValueFactory(new PropertyValueFactory<>("mennyiseg"));
        datumCol.setCellValueFactory(new PropertyValueFactory<>("datum"));

        Filekezelo ds = new Filekezelo();
        List<Termes> data = ds.getTermesLista();
        ObservableList<Termes> observableData = FXCollections.observableArrayList(data);
        termesTable.setItems(observableData);

        buzaDuloLabel.setText("Búza dűlők száma: " + ds.buzaDuloSzam());
        buzaOsszegLabel.setText("Búza összesen (q): " + ds.buzaOsszesen());
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

}
