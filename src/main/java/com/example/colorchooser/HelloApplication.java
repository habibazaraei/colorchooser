package com.example.colorchooser;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        var url = HelloApplication.class.getResource("/com/example/colorchooser/hello-view.fxml");
        var scene = new Scene(new FXMLLoader(url).load(), 520, 360);
        stage.setTitle("Color Chooser");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}




