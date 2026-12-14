package net.easyconn.carman.music.player;

/* JADX INFO: loaded from: classes7.dex */
public class PlayerStates {
    public static final int BUFFERING = 5;
    public static final int ERROR = 99;
    public static final int PLAYING = 3;
    public static final int READY_TO_PLAY = 2;
    public static final int STOPPED = 4;
    public int playerState = 4;

    public int get() {
        return this.playerState;
    }

    public synchronized boolean isBuffering() {
        return this.playerState == 5;
    }

    public synchronized boolean isPlaying() {
        return this.playerState == 3;
    }

    public synchronized boolean isReadyToPlay() {
        return this.playerState == 2;
    }

    public synchronized boolean isStopped() {
        return this.playerState == 4;
    }

    public void set(int i7) {
        this.playerState = i7;
    }
}
