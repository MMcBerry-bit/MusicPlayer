package com.mycompany.musicplayer;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public class StreamPlayer {
    
    private MediaPlayer mediaPlayer;
    
    public void play(String streamUrl) {
        stop();
        Media media = new Media(streamUrl);
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.play();
}

public void pause() {
    if (mediaPlayer != null) mediaPlayer.pause();
}

public void stop() {
    if (mediaPlayer != null) {
        mediaPlayer.stop();
        mediaPlayer.dispose();
        mediaPlayer = null;
    }
}

public void setVolume(double volume) {
    if (mediaPlayer != null) mediaPlayer.setVolume(volume);
}

public MediaPlayer getMediaPlayer(){
    return mediaPlayer;
}

}