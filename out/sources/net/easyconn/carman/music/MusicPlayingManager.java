package net.easyconn.carman.music;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import l2.b0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.music.constant.MusicConstant;
import net.easyconn.carman.music.playing.IMusicPlaying;
import net.easyconn.carman.music.playing.MusicPlayingPresenter;
import net.easyconn.carman.music.playing.SpotifyMusicPlayingPresenter;

/* JADX INFO: loaded from: classes7.dex */
public class MusicPlayingManager {
    private static volatile MusicPlayingManager manager;
    private String audioSource = MusicConstant.LOCAL_MUSIC;
    private IMusicPlaying musicPlaying;
    private SpotifyMusicPlayingPresenter spotifyMusicPlaying;

    private MusicPlayingManager() {
    }

    public static synchronized MusicPlayingManager get() {
        try {
            if (manager == null) {
                synchronized (MusicPlayingManager.class) {
                    try {
                        if (manager == null) {
                            manager = new MusicPlayingManager();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return manager;
    }

    public String getAudioSource() {
        return this.audioSource;
    }

    public IMusicPlaying getLocalMusicPlaying() {
        return this.musicPlaying;
    }

    public IMusicPlaying getMusicPlaying() {
        if (TextUtils.equals(this.audioSource, "com.spotify.music")) {
            initSpotify();
        } else {
            SpotifyMusicPlayingPresenter spotifyMusicPlayingPresenter = this.spotifyMusicPlaying;
            if (spotifyMusicPlayingPresenter != null) {
                spotifyMusicPlayingPresenter.releaseSpotify();
                this.spotifyMusicPlaying = null;
            }
        }
        return "com.spotify.music".equals(this.audioSource) ? this.spotifyMusicPlaying : this.musicPlaying;
    }

    @NonNull
    public SpotifyMusicPlayingPresenter getSpotifyMusicPlaying() {
        if (this.spotifyMusicPlaying == null) {
            this.spotifyMusicPlaying = SpotifyMusicPlayingPresenter.get();
        }
        return this.spotifyMusicPlaying;
    }

    public void initContext(Context context) {
        this.musicPlaying = new MusicPlayingPresenter(context);
        this.audioSource = b0.c(context);
    }

    public void initSpotify() {
        if (this.spotifyMusicPlaying == null) {
            this.spotifyMusicPlaying = SpotifyMusicPlayingPresenter.get();
        }
    }

    public void setAudioSource(String str) {
        this.audioSource = str;
        b0.k(x.a(), this.audioSource);
    }
}
