package net.easyconn.carman.music;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.player.PlayerEvents;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MusicServiceManager {
    public static final String TAG = "MusicServiceManager";
    private static MusicServiceManager controller;
    private long bindTime;
    private boolean bounded = false;

    @NonNull
    ServiceConnection connection = new ServiceConnection() { // from class: net.easyconn.carman.music.MusicServiceManager.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MusicServiceManager.this.bounded = true;
            MusicService.MusicBinder musicBinder = (MusicService.MusicBinder) iBinder;
            if (musicBinder != null) {
                L.e(MusicServiceManager.get().getClass().getSimpleName(), "----onServiceConnected---" + (System.currentTimeMillis() - MusicServiceManager.this.bindTime));
                MusicServiceManager.this.musicService = musicBinder.getMusicService();
                if (MusicServiceManager.this.listener != null) {
                    MusicServiceManager.this.listener.bindSuccess();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            L.e(getClass().getSimpleName(), "----onServiceDisconnected---" + System.currentTimeMillis());
            MusicServiceManager musicServiceManager = MusicServiceManager.this;
            musicServiceManager.bindService(musicServiceManager.context);
        }
    };
    private Context context;
    private BindListener listener;
    private MusicService musicService;

    public interface BindListener {
        void bindSuccess();
    }

    private MusicServiceManager() {
    }

    public static synchronized MusicServiceManager get() {
        try {
            if (controller == null) {
                synchronized (MusicServiceManager.class) {
                    try {
                        if (controller == null) {
                            controller = new MusicServiceManager();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return controller;
    }

    public static void sendAcquireBtA2dpCommand(Context context, String str) {
        b0 b0VarM = h0.k(context).m();
        L.d(TAG, "sendAcquireBtA2dpCommand: " + b0VarM.n() + " , " + b0VarM.m0() + " , " + MusicPlayerStatusManager.isOriginalPlaying());
        if (b0VarM.n() && !b0VarM.m0()) {
            b0VarM.C0(str, MusicPlayerStatusManager.isOriginalPlaying());
        }
    }

    public void bindService(@NonNull Context context) {
        this.context = context;
        context.bindService(new Intent(context, (Class<?>) MusicService.class), this.connection, 1);
        this.bindTime = System.currentTimeMillis();
    }

    public long getCurrentPosition() {
        MusicService musicService = this.musicService;
        if (musicService != null) {
            return musicService.getCurrentPosition();
        }
        return 0L;
    }

    public boolean isContainInfo() {
        MusicService musicService = this.musicService;
        return (musicService == null || musicService.getCurrentAudioInfo() == null) ? false : true;
    }

    public boolean isPlaying() {
        MusicService musicService = this.musicService;
        if (musicService != null) {
            return musicService.getStates().isPlaying() || this.musicService.getStates().isBuffering();
        }
        return false;
    }

    public void pause(String str) {
        if (this.musicService == null) {
            L.e(TAG, "pause: this musicService is null");
        } else {
            L.d(TAG, "------service---pause---");
            this.musicService.pause(str);
        }
    }

    public void play(@NonNull AudioInfo audioInfo, String str) {
        if (this.musicService == null) {
            L.e(TAG, "play: this musicService is null");
            return;
        }
        L.d(TAG, "-----------" + audioInfo.getPath());
        this.musicService.play(audioInfo, str);
        sendAcquireBtA2dpCommand(this.context, "startPlaying music");
    }

    public void resume(String str) {
        if (this.musicService == null || !MusicPlayerStatusManager.getInstance(this.context).canPlay()) {
            L.e(TAG, "resume: this musicService is null");
            return;
        }
        L.d(TAG, "------service---resume---");
        this.musicService.resume(str);
        sendAcquireBtA2dpCommand(this.context, "resume play music");
    }

    public void seek(int i7) {
        MusicService musicService = this.musicService;
        if (musicService != null) {
            musicService.seek(i7);
        } else {
            L.e(TAG, "seek: this musicService is null");
        }
    }

    public void seekTo(long j7) {
        MusicService musicService = this.musicService;
        if (musicService != null) {
            musicService.seekTo(j7);
        } else {
            L.e(TAG, "seekTo: this musicService is null");
        }
    }

    public void setBindListener(BindListener bindListener) {
        this.listener = bindListener;
        if (this.musicService == null) {
            L.d(TAG, "musicService is null");
            return;
        }
        L.d(TAG, "musicService is: " + this.musicService);
        this.listener.bindSuccess();
    }

    public void setPlayEvents(@NonNull PlayerEvents playerEvents) {
        L.i(TAG, "---------setPlayEvents----------" + playerEvents.toString());
        MusicService musicService = this.musicService;
        if (musicService != null) {
            musicService.setEventsListener(playerEvents);
        } else {
            L.e(TAG, "setPlayEvents: this musicService is null");
        }
    }

    public void setVolume(float f7) {
        if (this.musicService == null) {
            L.e(TAG, "setVolume: this musicService is null");
            return;
        }
        L.d(TAG, "---------setVolume-------" + f7);
        this.musicService.setVolume(f7);
    }

    public void stop(String str) {
        MusicService musicService = this.musicService;
        if (musicService != null) {
            musicService.stop(str);
        } else {
            L.e(TAG, "stop: this musicService is null");
        }
    }

    public void unBindService(@Nullable Context context) {
        ServiceConnection serviceConnection = this.connection;
        if (serviceConnection == null || !this.bounded || context == null) {
            return;
        }
        context.unbindService(serviceConnection);
    }
}
