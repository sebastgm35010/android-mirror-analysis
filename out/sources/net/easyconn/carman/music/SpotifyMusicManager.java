package net.easyconn.carman.music;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C;
import com.spotify.android.appremote.api.ConnectionParams;
import com.spotify.android.appremote.api.Connector;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.mappers.gson.GsonMapper;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifyMusicManager {
    private static final String AUTHED = "spotify_authed";
    public static String CLIENT_ID = null;
    public static String REDIRECT_URI = null;
    public static final String TAG = "SpotifyMusicManager";
    private static boolean mIsPlaying;
    private static SpotifyAppRemote mSpotifyAppRemote;
    private static SpotifyMusicManager spotifyMusicManager;
    private Context context;
    private List<OnSpotifyConnectedListener> listeners = new CopyOnWriteArrayList();
    private TimeOutRunnable timeOutRunnable;

    public interface OnSpotifyConnectedListener {
        default void onConnectFailure() {
        }

        void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6);
    }

    private static class TimeOutRunnable implements Runnable {

        @NonNull
        Connector.ConnectionListener listener;

        public TimeOutRunnable(@NonNull Connector.ConnectionListener connectionListener) {
            this.listener = connectionListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SpotifyMusicManager.mSpotifyAppRemote == null) {
                this.listener.onFailure(new Exception("connect time out !"));
            } else {
                L.d(SpotifyMusicManager.TAG, "TimeOutRunnable mSpotifyAppRemote isConnected ");
            }
        }
    }

    private SpotifyMusicManager(Context context) {
        this.context = context;
        initSpotify(context);
    }

    private void connect(final Context context, boolean z6) {
        if (CLIENT_ID == null || REDIRECT_URI == null) {
            throw new RuntimeException("请配置 CLIENT_ID 及REDIRECT_URI");
        }
        SpotifyAppRemote.disconnect(mSpotifyAppRemote);
        ConnectionParams connectionParamsBuild = new ConnectionParams.Builder(CLIENT_ID).setRedirectUri(REDIRECT_URI).showAuthView(z6).setJsonMapper(GsonMapper.create()).build();
        Connector.ConnectionListener connectionListener = new Connector.ConnectionListener() { // from class: net.easyconn.carman.music.SpotifyMusicManager.1
            @Override // com.spotify.android.appremote.api.Connector.ConnectionListener
            public void onConnected(SpotifyAppRemote spotifyAppRemote) {
                SpotifyAppRemote unused = SpotifyMusicManager.mSpotifyAppRemote = spotifyAppRemote;
                if (SpotifyMusicManager.this.timeOutRunnable != null) {
                    net.easyconn.carman.j.i().n(SpotifyMusicManager.this.timeOutRunnable);
                    SpotifyMusicManager.this.timeOutRunnable = null;
                }
                SpUtil.put(context, SpotifyMusicManager.AUTHED, Boolean.TRUE);
                L.d(SpotifyMusicManager.TAG, "onConnected listeners.size=" + SpotifyMusicManager.this.listeners.size());
                for (OnSpotifyConnectedListener onSpotifyConnectedListener : SpotifyMusicManager.this.listeners) {
                    if (onSpotifyConnectedListener != null) {
                        onSpotifyConnectedListener.onSpotifyConnected(SpotifyMusicManager.mSpotifyAppRemote, true);
                    }
                }
                HashMap map = new HashMap();
                map.put("syns-spotify", "成功");
                map.put("pxc-connect", (h0.k(context).m().n() || o0.z().O()) ? "连接" : "未连接");
                i1.onAction(NewMotion.SPOTIFY_SYNC.value, map);
            }

            @Override // com.spotify.android.appremote.api.Connector.ConnectionListener
            public void onFailure(Throwable th) {
                SpotifyAppRemote.disconnect(SpotifyMusicManager.mSpotifyAppRemote);
                SpotifyAppRemote unused = SpotifyMusicManager.mSpotifyAppRemote = null;
                L.d(SpotifyMusicManager.TAG, "onFailure listeners.size=" + SpotifyMusicManager.this.listeners.size());
                L.e(SpotifyMusicManager.TAG, th);
                for (OnSpotifyConnectedListener onSpotifyConnectedListener : SpotifyMusicManager.this.listeners) {
                    if (onSpotifyConnectedListener != null) {
                        onSpotifyConnectedListener.onConnectFailure();
                    }
                }
                HashMap map = new HashMap();
                map.put("syns-spotify", "失败");
                map.put("pxc-connect", (h0.k(context).m().n() || o0.z().O()) ? "连接" : "未连接");
                i1.onAction(NewMotion.SPOTIFY_SYNC.value, map);
            }
        };
        SpotifyAppRemote.connect(context, connectionParamsBuild, connectionListener);
        TimeOutRunnable timeOutRunnable = new TimeOutRunnable(connectionListener);
        this.timeOutRunnable = timeOutRunnable;
        net.easyconn.carman.j.q(timeOutRunnable, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
    }

    public static SpotifyMusicManager getInstance(Context context) {
        if (spotifyMusicManager == null) {
            spotifyMusicManager = new SpotifyMusicManager(context);
            L.d(TAG, "getInstance");
        }
        return spotifyMusicManager;
    }

    private void initSpotify(final Context context) {
        if (SpotifyAppRemote.isSpotifyInstalled(context)) {
            final boolean z6 = SpUtil.getBoolean(context, AUTHED, false);
            boolean z7 = Looper.myLooper() == Looper.getMainLooper();
            L.d(TAG, "initSpotify: " + z7);
            if (z7) {
                connect(context, !z6);
            } else {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56262b.lambda$initSpotify$0(context, z6);
                    }
                });
            }
        }
    }

    public static boolean isInstallSpotify() {
        return SpotifyAppRemote.isSpotifyInstalled(x.a());
    }

    public static boolean isSyncSpotify() {
        return mSpotifyAppRemote != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpotify$0(Context context, boolean z6) {
        connect(context, !z6);
    }

    public static void onPlayStateChange(Context context, boolean z6, String str) {
        L.d(TAG, "mIsPlaying: " + mIsPlaying + ", isPlaying: " + z6 + ",from = " + str);
        if (z6 == mIsPlaying) {
            return;
        }
        mIsPlaying = z6;
        String audioSource = MusicPlayingManager.get().getAudioSource();
        L.d(TAG, "audioSource is: " + audioSource);
        if (TextUtils.equals(audioSource, "com.spotify.music")) {
            if (str == null) {
                str = MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK;
            }
            MusicPlayerStatusManager.setOriginalPlaying(z6, str);
        }
        if (z6) {
            MusicServiceManager.sendAcquireBtA2dpCommand(context, "play spotify music");
        }
    }

    public void addSpotifyListener(OnSpotifyConnectedListener onSpotifyConnectedListener) {
        if (this.listeners.contains(onSpotifyConnectedListener)) {
            return;
        }
        L.d(TAG, "addSpotifyListener: " + onSpotifyConnectedListener);
        this.listeners.add(onSpotifyConnectedListener);
    }

    public void getSpotifyAppRemote(OnSpotifyConnectedListener onSpotifyConnectedListener) {
        addSpotifyListener(onSpotifyConnectedListener);
        StringBuilder sb = new StringBuilder();
        sb.append("getSpotifyAppRemote mSpotifyAppRemote != null is: ");
        sb.append(mSpotifyAppRemote != null);
        L.d(TAG, sb.toString());
        SpotifyAppRemote spotifyAppRemote = mSpotifyAppRemote;
        if (spotifyAppRemote == null) {
            initSpotify(this.context);
        } else if (onSpotifyConnectedListener != null) {
            onSpotifyConnectedListener.onSpotifyConnected(spotifyAppRemote, false);
        }
    }

    public void releaseSpotify() {
        SpotifyAppRemote.disconnect(mSpotifyAppRemote);
        mSpotifyAppRemote = null;
    }

    public void removeSpotifyListener(OnSpotifyConnectedListener onSpotifyConnectedListener) {
        L.d(TAG, "removeSpotifyListener: " + onSpotifyConnectedListener);
        this.listeners.remove(onSpotifyConnectedListener);
    }
}
