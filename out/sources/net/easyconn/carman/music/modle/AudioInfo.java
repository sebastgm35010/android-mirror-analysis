package net.easyconn.carman.music.modle;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class AudioInfo {
    private String album;
    private int albumId;
    private String artist;
    private long duration;
    private boolean isEpisode;
    private boolean isPodcast;
    private String path;
    private long playerDuration;
    private int songId;
    private String title;

    public AudioInfo(String str, String str2, String str3, int i7, int i8, String str4, long j7) {
        this.title = str;
        this.artist = str2;
        this.album = str3;
        this.albumId = i7;
        this.songId = i8;
        this.path = str4;
        this.duration = j7;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof AudioInfo)) {
            return false;
        }
        return this.path.equals(((AudioInfo) obj).path);
    }

    public String getAlbum() {
        return this.album;
    }

    public int getAlbumId() {
        return this.albumId;
    }

    public String getArtist() {
        return this.artist;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getPath() {
        return this.path;
    }

    public long getPlayerDuration() {
        return this.playerDuration;
    }

    public int getSongId() {
        return this.songId;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isEpisode() {
        return this.isEpisode;
    }

    public boolean isPodcast() {
        return this.isPodcast;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setAlbumId(int i7) {
        this.albumId = i7;
    }

    public void setArtist(String str) {
        this.artist = str;
    }

    public void setDuration(long j7) {
        this.duration = j7;
    }

    public void setEpisode(boolean z6) {
        this.isEpisode = z6;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPlayerDuration(long j7) {
        this.playerDuration = j7;
    }

    public void setPodcast(boolean z6) {
        this.isPodcast = z6;
    }

    public void setSongId(int i7) {
        this.songId = i7;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "AudioInfo{title='" + this.title + "', path='" + this.path + "'}";
    }

    public AudioInfo() {
    }
}
