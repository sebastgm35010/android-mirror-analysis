package net.easyconn.carman.music.player;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.CarbitRenderersFactory;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.NoOpCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.utils.MusicUtils;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class ExoAudioPlayer extends BaseAudioPlayer implements Player.Listener {
    private static final String DOWNLOAD_CONTENT_DIRECTORY = "exo_downloads";
    private static final String TAG = "ExoAudioPlayer";
    private static ExoAudioPlayer mLocalPlayer = null;
    public static boolean mUsbPlayingState = false;
    private static ExoAudioPlayer mXmlyPlayer;
    private DataSource.Factory dataSourceFactory;
    private DatabaseProvider databaseProvider;
    private Cache downloadCache;
    private File downloadDirectory;
    private String mPlayerType;
    private CarbitRenderersFactory mRenderersFactory;
    private MediaSource mediaSource;
    private ExoPlayer player;

    @Nullable
    private PlayerEvents events = null;

    @NonNull
    private PlayerStates state = new PlayerStates();

    @Nullable
    private String sourcePath = null;
    private int freezeCount = 0;
    private long lastPosition = 0;
    private boolean isLoading = false;
    private float mVolumeChangeRate = 1.0f;
    private boolean onPrepared = false;
    private boolean onPlayed = false;

    private ExoAudioPlayer(net.easyconn.carman.sdk_communication.l lVar, String str) {
        this.mPlayerType = "";
        L.d(TAG, "create exoPlayer:" + lVar);
        this.mPlayerType = str;
        initExoPlayer(x.a(), lVar, str);
    }

    private DataSource.Factory buildDataSourceFactory(Context context, String str) {
        return ImagesContract.LOCAL.equals(str) ? new DefaultDataSourceFactory(context, context.getPackageName()) : buildReadOnlyCacheDataSource(new DefaultDataSourceFactory(context, buildHttpDataSourceFactory(context)), getDownloadCache(context));
    }

    private HttpDataSource.Factory buildHttpDataSourceFactory(Context context) {
        return new DefaultHttpDataSource.Factory();
    }

    private MediaSource buildMediaSource(Uri uri) {
        int iInferContentType = Util.inferContentType(uri);
        MediaItem mediaItemBuild = new MediaItem.Builder().setUri(uri).build();
        if (iInferContentType == 0) {
            return new DashMediaSource.Factory(this.dataSourceFactory).createMediaSource(mediaItemBuild);
        }
        if (iInferContentType == 1) {
            return new SsMediaSource.Factory(this.dataSourceFactory).createMediaSource(mediaItemBuild);
        }
        if (iInferContentType == 2) {
            return new HlsMediaSource.Factory(this.dataSourceFactory).createMediaSource(mediaItemBuild);
        }
        if (iInferContentType == 4) {
            return new ProgressiveMediaSource.Factory(this.dataSourceFactory).createMediaSource(mediaItemBuild);
        }
        throw new IllegalStateException("Unsupported type: " + iInferContentType);
    }

    private static CacheDataSource.Factory buildReadOnlyCacheDataSource(DataSource.Factory factory, Cache cache) {
        return new CacheDataSource.Factory().setCache(cache).setUpstreamDataSourceFactory(factory).setCacheWriteDataSinkFactory(null).setFlags(2);
    }

    public static ExoAudioPlayer get(net.easyconn.carman.sdk_communication.l lVar, String str) {
        ExoAudioPlayer exoAudioPlayer;
        ExoAudioPlayer exoAudioPlayer2;
        if (ImagesContract.LOCAL.equals(str)) {
            ExoAudioPlayer exoAudioPlayer3 = mLocalPlayer;
            if (exoAudioPlayer3 != null) {
                return exoAudioPlayer3;
            }
            synchronized (ExoAudioPlayer.class) {
                try {
                    if (mLocalPlayer == null) {
                        mLocalPlayer = new ExoAudioPlayer(lVar, str);
                    }
                    exoAudioPlayer2 = mLocalPlayer;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return exoAudioPlayer2;
        }
        ExoAudioPlayer exoAudioPlayer4 = mXmlyPlayer;
        if (exoAudioPlayer4 != null) {
            return exoAudioPlayer4;
        }
        synchronized (ExoAudioPlayer.class) {
            try {
                if (mXmlyPlayer == null) {
                    mXmlyPlayer = new ExoAudioPlayer(lVar, str);
                }
                exoAudioPlayer = mXmlyPlayer;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return exoAudioPlayer;
    }

    private DatabaseProvider getDatabaseProvider(Context context) {
        if (this.databaseProvider == null) {
            this.databaseProvider = new ExoDatabaseProvider(context);
        }
        return this.databaseProvider;
    }

    private synchronized Cache getDownloadCache(Context context) {
        try {
            if (this.downloadCache == null) {
                this.downloadCache = new SimpleCache(new File(getDownloadDirectory(), DOWNLOAD_CONTENT_DIRECTORY), new NoOpCacheEvictor(), getDatabaseProvider(context));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.downloadCache;
    }

    private File getDownloadDirectory() {
        if (this.downloadDirectory == null) {
            this.downloadDirectory = new File(FileStorageManager.getDownloadDir(), DOWNLOAD_CONTENT_DIRECTORY);
        }
        return this.downloadDirectory;
    }

    private void initExoPlayer(Context context, net.easyconn.carman.sdk_communication.l lVar, String str) {
        this.dataSourceFactory = buildDataSourceFactory(context, str);
        CarbitRenderersFactory carbitRenderersFactory = new CarbitRenderersFactory(context, lVar);
        this.mRenderersFactory = carbitRenderersFactory;
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(context, carbitRenderersFactory).build();
        this.player = exoPlayerBuild;
        exoPlayerBuild.addListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pause$5(CountDownLatch countDownLatch) {
        L.d(TAG, "setPlayWhenReady false");
        this.player.setPlayWhenReady(false);
        this.state.set(2);
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pause$6() {
        this.events.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$play$0() {
        this.player.setPlayWhenReady(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$play$1(AudioInfo audioInfo) {
        play(audioInfo.getPath(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$play$4(String str, boolean z6) {
        try {
            this.sourcePath = str;
            this.mediaSource = buildMediaSource(Uri.parse(str));
            this.player.setPlayWhenReady(z6);
            this.player.prepare(this.mediaSource);
            this.onPrepared = false;
            this.onPlayed = false;
            this.state.set(5);
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$2(AudioInfo audioInfo) {
        play(audioInfo.getPath(), this.player.getPlayWhenReady());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$3(AudioInfo audioInfo) {
        play(audioInfo.getPath(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$11() {
        this.player.stop();
        this.player.setPlayWhenReady(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resume$7() {
        String str;
        if (this.state.get() == 99 || (this.player.getPlaybackState() == 1 && (str = this.sourcePath) != null && str.length() > 0)) {
            L.d(TAG, "post resume play :" + this.sourcePath);
            play(this.sourcePath, true);
            return;
        }
        L.e(TAG, "post state:" + this.state.get() + ",sourcePath:" + this.sourcePath);
        this.updateHandler.sendEmptyMessageDelayed(7, 200L);
        this.player.setPlayWhenReady(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seek$8(int i7) {
        if (this.player.getPlaybackState() != 1) {
            long duration = this.player.getDuration();
            long j7 = (((long) i7) * duration) / 100;
            this.player.seekTo(j7);
            L.d(TAG, "seek-->process:" + j7 + ",percent:" + i7 + ",duration:" + duration);
            return;
        }
        long duration2 = this.player.getDuration();
        PlayerEvents playerEvents = this.events;
        if (playerEvents != null && duration2 != C.TIME_UNSET) {
            long j8 = (((long) i7) * duration2) / 100;
            playerEvents.onPlayUpdate(this.sourcePath, i7, j8, duration2);
            L.d(TAG, "seek-->process:" + j8 + ",percent:" + i7 + ",duration:" + duration2);
        }
        play(this.sourcePath, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seekTo$9(long j7) {
        this.player.seekTo(j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVolume$10(float f7) {
        this.player.setVolume(f7 * this.mVolumeChangeRate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stop$12() {
        this.player.stop();
        this.player.setPlayWhenReady(false);
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public long getCurrentPosition() {
        return this.player.getCurrentPosition();
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public long getDuration() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            return exoPlayer.getDuration();
        }
        return 0L;
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    @NonNull
    public PlayerStates getStates() {
        return this.state;
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onLoadingChanged(boolean z6) {
        L.d(TAG, "onLoadingChanged-->isLoading:" + z6);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPlayerError(@NonNull PlaybackException playbackException) {
        L.e(TAG, playbackException, "onPlayerError-->error:" + playbackException.getMessage());
        this.updateHandler.removeMessages(7);
        if (this.events != null) {
            if ((playbackException.getCause() == null || !(playbackException.getCause() instanceof HttpDataSource.HttpDataSourceException)) && playbackException.getCause() != null) {
                this.events.onError(-3);
            } else {
                this.events.onError(PlayerEvents.ERROR_UNKNOWN);
            }
        }
        this.state.set(99);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPlayerStateChanged(boolean z6, int i7) {
        L.d(TAG, "onPlayerStateChanged-->playWhenReady:" + z6 + ",playbackState:" + i7);
        if (i7 == 2) {
            this.state.set(5);
            return;
        }
        if (i7 != 3) {
            if (i7 != 4) {
                return;
            }
            this.updateHandler.removeMessages(7);
            this.player.stop();
            PlayerEvents playerEvents = this.events;
            if (playerEvents != null) {
                playerEvents.onCompletion(this.player.getCurrentPosition(), this.player.getDuration());
                return;
            }
            return;
        }
        if (!this.onPrepared) {
            PlayerEvents playerEvents2 = this.events;
            if (playerEvents2 != null) {
                playerEvents2.onStart(this.player.getDuration());
            }
            this.onPrepared = true;
        }
        if (!this.onPlayed && z6) {
            PlayerEvents playerEvents3 = this.events;
            if (playerEvents3 != null) {
                playerEvents3.onPlay();
            }
            this.onPlayed = true;
        }
        if (!z6) {
            this.state.set(2);
            return;
        }
        this.player.setPlayWhenReady(true);
        this.state.set(3);
        PlayerEvents playerEvents4 = this.events;
        if (playerEvents4 != null) {
            playerEvents4.onResume();
        }
        this.updateHandler.sendEmptyMessageDelayed(7, 200L);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPositionDiscontinuity(int i7) {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onRepeatModeChanged(int i7) {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onSeekProcessed() {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onShuffleModeEnabledChanged(boolean z6) {
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void pause() {
        if (this.state.get() == 99) {
            L.e(TAG, "state is error");
            return;
        }
        this.updateHandler.removeMessages(7);
        long jCurrentTimeMillis = System.currentTimeMillis();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f56308b.lambda$pause$5(countDownLatch);
            }
        });
        if (this.updateHandler.getLooper() != Looper.getMainLooper()) {
            synchronized (countDownLatch) {
                try {
                    countDownLatch.await(1500L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e7) {
                    L.e(TAG, e7);
                }
            }
        } else {
            L.e(TAG, "This updateHandler is MainLooper");
        }
        String str = TAG;
        L.d(str, "pause cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (this.events != null) {
            L.d(str, "events onPause");
            this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56310b.lambda$pause$6();
                }
            });
        }
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void play(@NonNull final AudioInfo audioInfo) {
        String str = TAG;
        L.d(str, "play");
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f56302b.lambda$play$0();
            }
        });
        this.updateHandler.removeMessages(7);
        if (TextUtils.isEmpty(audioInfo.getPath())) {
            PlayerEvents playerEvents = this.events;
            if (playerEvents != null) {
                playerEvents.onError(-2);
            }
            this.state.set(99);
            return;
        }
        if (MusicUtils.INSTANCE.isHttpUrl(audioInfo.getPath())) {
            PlayerEvents playerEvents2 = this.events;
            if (playerEvents2 != null) {
                playerEvents2.onError(-3);
            }
            this.state.set(99);
            return;
        }
        if (new File(audioInfo.getPath()).exists()) {
            this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56303b.lambda$play$1(audioInfo);
                }
            });
            return;
        }
        L.d(str, "Local audio file not exist!");
        PlayerEvents playerEvents3 = this.events;
        if (playerEvents3 != null) {
            playerEvents3.onError(-1);
        }
        this.state.set(99);
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void prepare(@NonNull final AudioInfo audioInfo) {
        String str = TAG;
        L.d(str, "prepare: " + audioInfo);
        reset();
        this.updateHandler.removeMessages(7);
        if (TextUtils.isEmpty(audioInfo.getPath())) {
            PlayerEvents playerEvents = this.events;
            if (playerEvents != null) {
                playerEvents.onError(-2);
            }
            this.state.set(99);
            return;
        }
        if (MusicUtils.INSTANCE.isHttpUrl(audioInfo.getPath())) {
            this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56298b.lambda$prepare$2(audioInfo);
                }
            });
            return;
        }
        if (new File(audioInfo.getPath()).exists()) {
            this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56300b.lambda$prepare$3(audioInfo);
                }
            });
            return;
        }
        L.d(str, "Local audio file not exist!");
        PlayerEvents playerEvents2 = this.events;
        if (playerEvents2 != null) {
            playerEvents2.onError(-1);
        }
        this.state.set(99);
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void release() {
        L.d(TAG, "release");
        this.updateHandler.removeMessages(7);
        this.player.release();
        this.state.set(4);
        Cache cache = this.downloadCache;
        if (cache != null) {
            cache.release();
        }
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void reset() {
        L.ps(TAG, "reset");
        this.sourcePath = "";
        this.updateHandler.removeMessages(7);
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f56295b.lambda$reset$11();
            }
        });
        this.state.set(4);
        this.onPrepared = false;
        this.onPlayed = false;
        this.freezeCount = 0;
        this.lastPosition = 0L;
        this.isLoading = false;
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void resume() {
        String str = TAG;
        L.d(str, "resume:" + this.sourcePath);
        if (TextUtils.isEmpty(this.sourcePath) || MusicUtils.INSTANCE.isHttpUrl(this.sourcePath) || new File(this.sourcePath).exists()) {
            this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56307b.lambda$resume$7();
                }
            });
            return;
        }
        L.d(str, "Local audio file not exist!");
        PlayerEvents playerEvents = this.events;
        if (playerEvents != null) {
            playerEvents.onError(-1);
        }
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void seek(final int i7) {
        if (this.state.get() == 99) {
            return;
        }
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f56296b.lambda$seek$8(i7);
            }
        });
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void seekTo(final long j7) {
        L.d(TAG, "seekto :" + j7 + ",state:" + this.state.get());
        if (this.state.get() == 99) {
            return;
        }
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f56305b.lambda$seekTo$9(j7);
            }
        });
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void setEventsListener(PlayerEvents playerEvents) {
        this.events = playerEvents;
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void setVolume(final float f7) {
        if (this.state.get() == 99) {
            return;
        }
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f56292b.lambda$setVolume$10(f7);
            }
        });
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    public void stop() {
        L.d(TAG, "stop");
        this.updateHandler.removeMessages(7);
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f56294b.lambda$stop$12();
            }
        });
        this.state.set(4);
        PlayerEvents playerEvents = this.events;
        if (playerEvents != null) {
            playerEvents.onStop();
        }
    }

    @Override // net.easyconn.carman.music.player.BaseAudioPlayer
    protected void updateEvents() {
        long duration = this.player.getDuration();
        if (duration == C.TIME_UNSET) {
            duration = this.player.getBufferedPosition();
        }
        long j7 = duration;
        long currentPosition = this.player.getCurrentPosition();
        int i7 = j7 == 0 ? 0 : (int) ((100 * currentPosition) / j7);
        PlayerEvents playerEvents = this.events;
        if (playerEvents != null) {
            playerEvents.onPlayUpdate(this.sourcePath, i7, currentPosition, j7);
        }
        int bufferedPercentage = MusicUtils.INSTANCE.isHttpUrl(this.sourcePath) ? this.player.getBufferedPercentage() : 100;
        PlayerEvents playerEvents2 = this.events;
        if (playerEvents2 != null) {
            playerEvents2.onBuffering(bufferedPercentage);
        }
        if (this.lastPosition == currentPosition) {
            this.freezeCount++;
        } else {
            this.freezeCount = 0;
        }
        if (this.freezeCount >= 3 && !this.isLoading && this.player.getPlaybackState() == 2) {
            PlayerEvents playerEvents3 = this.events;
            if (playerEvents3 != null) {
                playerEvents3.onLoading(true);
            }
            this.isLoading = true;
        } else if (this.freezeCount == 0 && this.isLoading && this.player.getPlaybackState() != 2) {
            PlayerEvents playerEvents4 = this.events;
            if (playerEvents4 != null) {
                playerEvents4.onLoading(false);
            }
            this.isLoading = false;
        }
        this.lastPosition = currentPosition;
        if (!MusicPlayerStatusManager.isLocked() && MusicPlayerStatusManager.isOriginalPlaying() && this.state.isReadyToPlay()) {
            resume();
        }
        L.d(TAG, "presentationTimeUs:" + currentPosition + ",bufferedPercentage:" + bufferedPercentage + ",isReadyToPlay:" + this.state.isReadyToPlay());
        this.updateHandler.sendEmptyMessageDelayed(7, 1000L);
    }

    private void play(final String str, final boolean z6) {
        L.ps(TAG, "play url：" + str + ",playWhenReady=" + z6);
        if (str == null || str.length() <= 0) {
            return;
        }
        this.updateHandler.post(new Runnable() { // from class: net.easyconn.carman.music.player.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f56289b.lambda$play$4(str, z6);
            }
        });
    }
}
