package com.eventhorizon.ui;

import com.eventhorizon.core.*;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Main interactive simulator screen and its controls. */
public class SimulatorView extends BorderPane {
    private final Canvas canvas=new Canvas(1280,800);
    private final GraphicsContext gc=canvas.getGraphicsContext2D();
    private final BlackHole blackHole=new BlackHole(640,380,12.4,0.72,75);
    // Polymorphism: one collection stores different CelestialBody implementations.
    private final List<CelestialBody> entities=new ArrayList<>();

    public SimulatorView(Runnable onHome) {
        setStyle("-fx-background-color: #070F12;");
        StackPane stage=new StackPane(canvas); setCenter(stage);
        Label title=new Label("GARGANTUA  /  SIMULATION LAB");
        title.setStyle("-fx-text-fill: #D8F5F0; -fx-font-size: 17px; -fx-font-weight: bold;");
        Button home=new Button("Home"); home.setOnAction(e -> onHome.run());
        Button theory=new Button("Theory & Info"); theory.setOnAction(e -> showTheoryDialog());
        Button photon=new Button("Launch Photon"); photon.setOnAction(e -> entities.add(new Photon(300,260,5.2,0.3)));
        Button reset=new Button("Reset Objects"); reset.setOnAction(e -> entities.clear());
        Slider mass=new Slider(2,50,12.4); mass.setPrefWidth(180);
        mass.valueProperty().addListener((obs,oldV,newV)->blackHole.setMassForSimulation(newV.doubleValue()));
        Label massLabel=new Label("Mass");
        HBox controls=new HBox(14,title,massLabel,mass,photon,theory,reset,home);
        controls.setAlignment(Pos.CENTER); controls.setPadding(new Insets(16));
        controls.setStyle("-fx-background-color: #0D1A20;");
        controls.getChildren().forEach(n -> { if(n instanceof Label l) l.setStyle("-fx-text-fill: #D8F5F0;"); });
        setTop(controls);
        canvas.setOnMouseClicked(e -> {
            double dx=blackHole.getX()-e.getX(),dy=blackHole.getY()-e.getY();
            double dist=Math.max(Math.hypot(dx,dy),40);
            double speed=Math.sqrt((blackHole.getMass()*24)/dist)*0.95;
            entities.add(new Star(e.getX(),e.getY(),(-dy/dist)*speed,(dx/dist)*speed,1.0));
        });
        new AnimationTimer(){
            @Override public void handle(long now){
                gc.setFill(Color.web("#070F12")); gc.fillRect(0,0,canvas.getWidth(),canvas.getHeight());
                drawStars(); blackHole.render(gc);
                Iterator<CelestialBody> it=entities.iterator();
                while(it.hasNext()){ CelestialBody body=it.next(); body.update(1.0,blackHole); body.render(gc);
                    if(body instanceof Star s && s.isCaptured()) it.remove();
                    else if(body instanceof Photon p && p.isCaptured()) it.remove();
                }
                gc.setFill(Color.web("#A9C7C4")); gc.fillText("Click anywhere to add a star  •  Launch Photon to test light bending",24,30);
            }
        }.start();
    }
    private void drawStars(){
        gc.setFill(Color.web("#C8E7FF",0.8));
        for(int i=0;i<90;i++){ double x=(i*173)%1280, y=(i*97)%800; gc.fillOval(x,y,1.8,1.8); }
    }
    private void showTheoryDialog(){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Black Hole Theory & Info"); alert.setHeaderText("Simplified physics reference");
        alert.setContentText("1. Event Horizon: the boundary beyond which light cannot escape.\n"+
          "2. Photon Sphere: a region where light can follow unstable circular paths.\n"+
          "3. Hawking Radiation: a theoretical thermal effect; its temperature is inversely related to black-hole mass.\n\n"+
          "Note: this project uses a simplified visual model, not a full general-relativity calculation.");
        alert.showAndWait();
    }
}
