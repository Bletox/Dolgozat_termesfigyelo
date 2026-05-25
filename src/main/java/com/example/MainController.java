/*
* File: MainController.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft I/N
* Date: 2026-05-24
* Github: https://github.com/Bletox/Dolgozat_termesfigyelo.git
* Licenc: MIT
*/

package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MainController {

    @FXML
    void onClickAboutButton(ActionEvent event) {
    	App.setRoot("aboutScene");
    }

    @FXML
    void onClickTableButton(ActionEvent event) {
    	App.setRoot("tableScene");
    }
}    

