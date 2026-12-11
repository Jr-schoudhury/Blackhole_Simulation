package com.eventhorizon.intro;

import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

/** Landing mini-game. The user can launch the mini black hole or skip to the lab. */
public class StartHoopView extends StackPane {
    private double ballX=240, ballY=460, vx=0, vy=0;
    private boolean launched;
    private final double hoopX=940, hoopY=360, rimW=92;

    public StartHoopView(Runnable onEnterSimulator) {
        setStyle("-fx-background-color: #070F12;");
        Canvas canvas=new Canvas(1280,800); GraphicsContext gc=canvas.getGraphicsContext2D();
        Button skip=new Button("Enter Simulator"); skip.setOnAction(e -> onEnterSimulator.run());
        Button launch=new Button("Quick Dunk"); launch.setOnAction(e -> {
            ballX=240; ballY=460; double t=46.0;
            vx=(hoopX-ballX)/t; vy=(hoopY-ballY-0.5*0.42*t*t)/t; launched=true;
        });
        Label heading=new Label("EVENT HORIZON  |  Send the mini black hole through the hoop");
        heading.setStyle("-fx-text-fill: #D8F5F0; -fx-font-size: 18px;");
        HBox top=new HBox(18,heading,skip); top.setAlignment(Pos.CENTER); top.setPadding(new Insets(24));
        HBox bottom=new HBox(12,launch); bottom.setAlignment(Pos.CENTER); bottom.setPadding(new Insets(24));
        BorderPane hud=new BorderPane(); hud.setTop(top); hud.setBottom(bottom); hud.setPickOnBounds(false);
        getChildren().addAll(canvas,hud);
        AnimationTimer timer=new AnimationTimer(){
            @Override public void handle(long now){
                gc.setFill(Color.web("#070F12")); gc.fillRect(0,0,1280,800);
                gc.setFill(Color.web("#101E28"));
                for(int i=0;i<65;i++){ double x=(i*197)%1280, y=(i*113)%800; gc.fillOval(x,y,2,2); }
                gc.setStroke(Color.web("#4FDBC8")); gc.setLineWidth(5); gc.strokeLine(hoopX-rimW/2,hoopY,hoopX+rimW/2,hoopY);
                if(launched){ vy+=0.42; ballX+=vx; ballY+=vy;
                    if(vy>0 && Math.abs(ballX-hoopX)<36 && Math.abs(ballY-hoopY)<20){ stop(); onEnterSimulator.run(); }
                    if(ballX>1300 || ballY>820){ launched=false; ballX=240; ballY=460; }
                }
                gc.setFill(Color.web("#03050A")); gc.fillOval(ballX-24,ballY-24,48,48);
                gc.setStroke(Color.web("#4FDBC8")); gc.setLineWidth(2); gc.strokeOval(ballX-24,ballY-24,48,48);
            }
        }; timer.start();
    }
}
