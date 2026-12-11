package com.eventhorizon.ui;

import com.eventhorizon.intro.StartHoopView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override public void start(Stage stage) {
        Scene scene=new Scene(new StartHoopView(() -> sceneRoot(stage)),1280,800);
        stage.setTitle("Event Horizon — Black Hole Simulator"); stage.setMinWidth(1000); stage.setMinHeight(700);
        stage.setScene(scene); stage.show();
    }
    private void sceneRoot(Stage stage){ stage.getScene().setRoot(new SimulatorView(() -> stage.getScene().setRoot(new StartHoopView(() -> sceneRoot(stage))))); }
    public static void main(String[] args){ launch(args); }
}
