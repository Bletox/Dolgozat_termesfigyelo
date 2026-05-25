/*
* File: App.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft I/N
* Date: 2026-05-24
* Github: https://github.com/Bletox/Dolgozat_termesfigyelo.git
* Licenc: MIT
*/

package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("mainScene"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) {
        try {
            trySetRoot(fxml);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void trySetRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}