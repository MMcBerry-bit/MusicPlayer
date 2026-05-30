package com.mycompany.musicplayer;

import javafx.application.Application;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.List;

public class PlayerUI extends Application {
    
    private SoundCloudClient client = new SoundCloudClient();
    private StreamPlayer player = new StreamPlayer();
    private ObservableList<Track> trackList = FXCollections.observableArrayList();
    private Track currentTrack = null;

    @Override
    public void start(Stage stage) {
        stage.setTitle("🎤 Rap Music Player");

        // Search bar
        TextField searchField = new TextField();
        searchField.setPromptText("Search for rap artists or songs...");
        searchField.setPrefWidth(300);
        Button searchBtn = new Button("Search");
        HBox searchBar = new HBox(10, searchField, searchBtn);
        searchBar.setPadding(new Insets(10));
        searchBar.setAlignment(Pos.CENTER);

        // Results list
        ListView<Track> listView = new ListView<>(trackList);
        listView.setPrefHeight(350);

        // Status label
        Label statusLabel = new Label("Search for a track to begin.");

        // Playback controls
        Button playBtn = new Button("▶ Play");
        Button pauseBtn = new Button("⏸ Pause");
        Button stopBtn  = new Button("⏹ Stop");
        Slider volumeSlider = new Slider(0, 1, 0.8);
        volumeSlider.setPrefWidth(120);
        Label volLabel = new Label("Vol:");
        HBox controls = new HBox(10, playBtn, pauseBtn, stopBtn, volLabel, volumeSlider);
        controls.setPadding(new Insets(10));
        controls.setAlignment(Pos.CENTER);

    // Main layout
    VBox root = new VBox(10, searchBar, listView, statusLabel, controls);
    root.setPadding(new Insets(15));

    // Search button action
    searchBtn.setOnAction(e -> {
        String query = searchField.getText().trim();
        if (query.isEmpty()) return;
        statusLabel.setText("Searching...");
        trackList.clear();
        new Thread(() -> {
            try {
                List<Track> results = client.searchTracks(query);
                javafx.application.Platform.runLater(() -> {
                    trackList.addAll(results);
                    statusLabel.setText("Found " + results.size() + " tracks.");
                });
            } catch (Exception ex){
                javafx.application.Platform.runLater(() ->
                    statusLabel.setText("Error: " + ex.getMessage()));
            }
        }).start();
    });

    // Press Enter to search
    searchField.setOnAction(e -> searchBtn.fire());

    // Play button action
    playBtn.setOnAction(e -> {
        Track selected = listView.getSelectionModel().getSelectedItem();
        if (selected == null){
            statusLabel.setText("Select a track first.");
            return;        
        }
        currentTrack = selected;
        statusLabel.setText("Now Playing: " + currentTrack);
        player.play(currentTrack.getStreamUrl());
    });

    // Double-click a track to play
    listView.setOnMouseClicked(e -> {
        if (e.getClickCount() == 2) playBtn.fire();
    });

    pauseBtn.setOnAction(e -> player.pause());
    stopBtn.setOnAction(e -> { player.stop(); statusLabel.setText("Stopped."); });
    volumeSlider.valueProperty().addListener((obs, oldVal, newVal) ->
            player.setVolume(newVal.doubleValue()));

    Scene scene = new Scene(root, 500, 530);
    stage.setScene(scene);
    stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}