package net.easyconn.carman.music;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.RemoteControlClient;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.MimeTypes;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.playing.IMusicPlaying;
import net.easyconn.carman.music.utils.MusicUtils;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class CustomAudioManager {
    public static final String CUSTOM_AUDIO_MANAGER = "CustomAudioManager";
    private static final int FADEDOWN = 5;
    private static final int FADEUP = 6;
    private static final int FOCUSCHANGE = 4;
    private static final float MAX_VOLUME = 1.0f;
    public static final String MEDIA_PLAYER_HANDLER = "MediaPlayerHandler";
    private static final float MIN_VOLUME = 0.3f;
    public static final String TAG = "CustomAudioManager";
    public static final int TRACK_PAUSE = 12;
    public static final int TRACK_PLAY = 11;
    private static final int TRACK_RESUME = 14;
    private static final int TRACK_STOP = 10;
    public static final int TRACK_WENT_TO_NEXT = 7;
    public static final int TRACK_WENT_TO_PREV = 8;
    private static CustomAudioManager manager;

    @Nullable
    private AudioManager mAudioManager;
    private Context mContext;

    @NotNull
    private Handler mMediaPlayerHandler = new Handler(new Handler.Callback() { // from class: net.easyconn.carman.music.CustomAudioManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            String str = CustomAudioManager.TAG;
            L.d(str, "handleMessage：" + CustomAudioManager.formatMsg(message.what, message.arg1) + " ," + message.obj);
            int i7 = message.what;
            String string = CustomAudioManager.MEDIA_PLAYER_HANDLER;
            switch (i7) {
                case 4:
                    L.e(str, "FOCUSCHANGE:" + message.arg1);
                    int i8 = message.arg1;
                    if (i8 != -3) {
                        if (i8 != -2) {
                            if (i8 != -1) {
                                if (i8 != 1) {
                                    if (i8 == 2) {
                                        MusicPlayerStatusManager.getInstance(CustomAudioManager.this.mContext).resumePlayByThirdMusic();
                                    } else if (i8 != 3) {
                                        L.e(str, "Unknown audio focus change code");
                                    }
                                    break;
                                } else {
                                    MusicPlayerStatusManager.getInstance(CustomAudioManager.this.mContext).resumePlayByThirdMusic();
                                    MusicPlayerStatusManager.getInstance(CustomAudioManager.this.mContext).resumePlayByThirdTTS();
                                    if (MusicPlayerStatusManager.isOriginalPlaying() && !MusicPlayerStatusManager.isLocked()) {
                                        CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(11, MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS_GAIN).sendToTarget();
                                        break;
                                    }
                                }
                            } else {
                                MusicPlayingManager.get().getLocalMusicPlaying().pause(MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS);
                                CustomAudioManager.this.releaseRemoteClient();
                                break;
                            }
                        } else {
                            MusicPlayerStatusManager.getInstance(CustomAudioManager.this.mContext).pausePlayByThirdMusic();
                            break;
                        }
                    }
                    break;
                case 5:
                    if (MusicServiceManager.get().isPlaying()) {
                        MusicServiceManager.get().setVolume(CustomAudioManager.MIN_VOLUME);
                    }
                    break;
                case 6:
                    if (MusicServiceManager.get().isPlaying()) {
                        MusicServiceManager.get().setVolume(1.0f);
                    }
                    break;
                case 7:
                    if (CustomAudioManager.this.executePlaying()) {
                        IMusicPlaying musicPlaying = MusicPlayingManager.get().getMusicPlaying();
                        Object obj = message.obj;
                        if (obj != null) {
                            string = obj.toString();
                        }
                        musicPlaying.playNext(string);
                    }
                    break;
                case 8:
                    if (CustomAudioManager.this.executePlaying()) {
                        IMusicPlaying musicPlaying2 = MusicPlayingManager.get().getMusicPlaying();
                        Object obj2 = message.obj;
                        if (obj2 != null) {
                            string = obj2.toString();
                        }
                        musicPlaying2.playPrev(string);
                    }
                    break;
                case 10:
                    IMusicPlaying musicPlaying3 = MusicPlayingManager.get().getMusicPlaying();
                    Object obj3 = message.obj;
                    if (obj3 != null) {
                        string = obj3.toString();
                    }
                    musicPlaying3.pause(string);
                    break;
                case 11:
                    if (CustomAudioManager.this.executePlaying() && !MusicServiceManager.get().isPlaying()) {
                        IMusicPlaying musicPlaying4 = MusicPlayingManager.get().getMusicPlaying();
                        Object obj4 = message.obj;
                        if (obj4 != null) {
                            string = obj4.toString();
                        }
                        musicPlaying4.resume(string);
                        break;
                    }
                    break;
                case 12:
                    IMusicPlaying musicPlaying5 = MusicPlayingManager.get().getMusicPlaying();
                    Object obj5 = message.obj;
                    if (obj5 != null) {
                        string = obj5.toString();
                    }
                    musicPlaying5.pause(string);
                    CustomAudioManager.this.sendMusicState(2);
                    CustomAudioManager.this.updatePlaybackState(2, -1L);
                    break;
                case 14:
                    if (CustomAudioManager.this.executePlaying()) {
                        IMusicPlaying musicPlaying6 = MusicPlayingManager.get().getMusicPlaying();
                        Object obj6 = message.obj;
                        if (obj6 != null) {
                            string = obj6.toString();
                        }
                        musicPlaying6.resume(string);
                    }
                    break;
            }
            return false;
        }
    });
    private MediaSession mMediaSession;
    private MyReceiver mMyReceiver;
    private long mPlayingPosition;
    private RemoteControlClient mRemoteControlClient;

    public class MyReceiver extends BroadcastReceiver {
        boolean mIsPauseMusic = true;

        public MyReceiver(Context context) {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006a  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public synchronized void onReceive(Context context, @Nullable Intent intent) {
            byte b7;
            if (intent != null) {
                try {
                    if (intent.getAction() != null) {
                        String action = intent.getAction();
                        boolean booleanExtra = intent.getBooleanExtra("IsThirdTTS", false);
                        String str = CustomAudioManager.TAG;
                        L.d(str, "onReceive -> action: " + action + ", IsThirdTTS: " + booleanExtra);
                        switch (action.hashCode()) {
                            case -975066254:
                                if (!action.equals(MusicPlayerStatusManager.BC_WHEN_SPEECH_CREATE)) {
                                    b7 = -1;
                                } else {
                                    b7 = 2;
                                }
                                break;
                            case 366535748:
                                if (!action.equals(MusicPlayerStatusManager.BC_WHEN_SPEECH_DESTROY)) {
                                    b7 = -1;
                                } else {
                                    b7 = 3;
                                }
                                break;
                            case 727820391:
                                if (!action.equals(MusicPlayerStatusManager.BC_WHEN_TTS_END)) {
                                    b7 = -1;
                                } else {
                                    b7 = 1;
                                }
                                break;
                            case 837703407:
                                if (!action.equals(MusicPlayerStatusManager.BC_WHEN_TTS_START)) {
                                    b7 = -1;
                                } else {
                                    b7 = 0;
                                }
                                break;
                            default:
                                b7 = -1;
                                break;
                        }
                        if (b7 != 0) {
                            if (b7 != 1) {
                                if (b7 == 2) {
                                    L.d(str, "isOriginalPlaying: " + MusicPlayerStatusManager.isOriginalPlaying());
                                    if (MusicPlayerStatusManager.isOriginalPlaying()) {
                                        CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(12).sendToTarget();
                                    }
                                    MusicPlayerStatusManager.setMusicLockWhen("SPEECH", true);
                                } else if (b7 == 3) {
                                    MusicPlayerStatusManager.setMusicLockWhen("SPEECH", false);
                                    if (MusicPlayerStatusManager.isOriginalPlaying() && !MusicPlayerStatusManager.isLocked()) {
                                        CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(14).sendToTarget();
                                    }
                                } else if (intent.getAction().equals("android.media.AUDIO_BECOMING_NOISY")) {
                                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                                    if (defaultAdapter != null && defaultAdapter.getProfileConnectionState(1) == 0) {
                                        L.d(str, "ACTION_AUDIO_BECOMING_NOISY");
                                        try {
                                            MusicPlayingManager.get().getMusicPlaying().pause(MusicPlayerStatusManager.STATUS_CHANGE_BT);
                                        } catch (Exception e7) {
                                            L.e(CustomAudioManager.TAG, e7);
                                        }
                                    }
                                } else if (MusicPlayerStatusManager.BC_WHEN_AUDIO_FOCUS_CHANGE.equals(action)) {
                                    CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(4, intent.getIntExtra("focusChange", 0), 0).sendToTarget();
                                }
                            } else if (!h0.k(CustomAudioManager.this.mContext).m().n0() || booleanExtra) {
                                CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(6).sendToTarget();
                            }
                        } else if (!h0.k(CustomAudioManager.this.mContext).m().n0() || booleanExtra) {
                            CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(5).sendToTarget();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static String formatMsg(int i7, int i8) {
        switch (i7) {
            case 4:
                if (i8 == -3) {
                    return "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK";
                }
                if (i8 == -2) {
                    return "AUDIOFOCUS_LOSS_TRANSIENT";
                }
                if (i8 == -1) {
                    return MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS;
                }
                if (i8 == 1) {
                    return MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS_GAIN;
                }
                if (i8 != 2) {
                    return i8 != 3 ? "UNKNOW" : "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK";
                }
                return "AUDIOFOCUS_GAIN_TRANSIENT";
            case 5:
                return "FADEDOWN";
            case 6:
                return "FADEUP";
            case 7:
                return "TRACK_WENT_TO_NEXT";
            case 8:
                return "TRACK_WENT_TO_PREV";
            case 9:
            case 13:
            default:
                return "unknow:" + i7;
            case 10:
                return "TRACK_STOP";
            case 11:
                return "TRACK_PLAY";
            case 12:
                return "TRACK_PAUSE";
            case 14:
                return "TRACK_RESUME";
        }
    }

    public static synchronized CustomAudioManager get() {
        try {
            if (manager == null) {
                manager = new CustomAudioManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return manager;
    }

    private void initAudio() {
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) this.mContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        }
    }

    private void initReceiver() {
        this.mMyReceiver = new MyReceiver(this.mContext);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        if (Build.VERSION.SDK_INT >= 26) {
            this.mContext.registerReceiver(this.mMyReceiver, intentFilter, 2);
        } else {
            this.mContext.registerReceiver(this.mMyReceiver, intentFilter);
        }
        MusicPlayerStatusManager.getInstance(this.mContext).setBroadcastReceiver(this.mMyReceiver);
    }

    @TargetApi(21)
    private void updateMediaMetadata(@Nullable AudioInfo audioInfo, long j7) {
        if (this.mMediaSession == null || audioInfo == null || h0.k(this.mContext).m().m0()) {
            return;
        }
        String str = TAG;
        L.d(str, "updateMediaMetadata info = " + audioInfo);
        MediaMetadata.Builder builder = new MediaMetadata.Builder();
        builder.putString("android.media.metadata.ALBUM_ARTIST", TextUtils.isEmpty(audioInfo.getArtist()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_artist) : audioInfo.getArtist());
        builder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, TextUtils.isEmpty(audioInfo.getAlbum()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_album) : audioInfo.getAlbum());
        builder.putString("android.media.metadata.ARTIST", TextUtils.isEmpty(audioInfo.getArtist()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_artist) : audioInfo.getArtist());
        builder.putString("android.media.metadata.TITLE", TextUtils.isEmpty(audioInfo.getTitle()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_song) : audioInfo.getTitle());
        builder.putLong("android.media.metadata.DURATION", j7);
        if (audioInfo.getSongId() >= 0 || audioInfo.getAlbumId() < 0) {
            L.d(str, "info getSongId = " + audioInfo.getSongId() + ", info.getAlbumId = " + audioInfo.getAlbumId());
        }
        Bitmap artworkBitmap = MusicUtils.INSTANCE.getArtworkBitmap(this.mContext, audioInfo.getSongId(), audioInfo.getAlbumId());
        if (artworkBitmap != null) {
            builder.putBitmap(MediaMetadataCompat.METADATA_KEY_ART, artworkBitmap);
        } else {
            L.e(str, "METADATA_KEY_ART bitmap is null");
        }
        this.mMediaSession.setMetadata(builder.build());
        if (artworkBitmap != null) {
            artworkBitmap.recycle();
        }
    }

    public void destroy() {
        releaseRemoteClient();
        Context context = this.mContext;
        if (context != null) {
            context.unregisterReceiver(this.mMyReceiver);
        }
        MusicPlayerStatusManager.getInstance(this.mContext).setBroadcastReceiver(null);
    }

    public boolean executePlaying() {
        if (!MusicPlayerStatusManager.getInstance(this.mContext).canPlay()) {
            return false;
        }
        MusicServiceManager.get().setVolume(1.0f);
        L.d(TAG, "executePlaying TRACK_PLAY");
        sendMusicState(3);
        updatePlaybackState(3, 0L);
        return true;
    }

    public void initContext(Context context) {
        this.mContext = context.getApplicationContext();
        initAudio();
        initReceiver();
    }

    public void initRemoteControl() {
        L.d(TAG, "initRemoteControl");
        if (this.mMediaSession == null) {
            MediaSession mediaSession = new MediaSession(this.mContext, CUSTOM_AUDIO_MANAGER);
            this.mMediaSession = mediaSession;
            mediaSession.setFlags(3);
            this.mMediaSession.setPlaybackState(new PlaybackState.Builder().setActions(1591L).setState(3, -1L, 1.0f).build());
            this.mMediaSession.setActive(true);
            this.mMediaSession.setCallback(new MediaSession.Callback() { // from class: net.easyconn.carman.music.CustomAudioManager.2
                @Override // android.media.session.MediaSession.Callback
                @TargetApi(21)
                public void onPause() {
                    L.d(CustomAudioManager.TAG, "headset control onPause");
                    if (h0.k(CustomAudioManager.this.mContext).m().m0()) {
                        return;
                    }
                    super.onPause();
                    CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(12, MusicPlayerStatusManager.STATUS_CHANGE_BT).sendToTarget();
                }

                @Override // android.media.session.MediaSession.Callback
                @TargetApi(21)
                public void onPlay() {
                    L.d(CustomAudioManager.TAG, "headset control onPlay");
                    if (h0.k(CustomAudioManager.this.mContext).m().m0()) {
                        return;
                    }
                    super.onPlay();
                    CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(11, MusicPlayerStatusManager.STATUS_CHANGE_BT).sendToTarget();
                }

                @Override // android.media.session.MediaSession.Callback
                @TargetApi(21)
                public void onSkipToNext() {
                    L.d(CustomAudioManager.TAG, "headset control onSkipToNext");
                    if (h0.k(CustomAudioManager.this.mContext).m().m0()) {
                        return;
                    }
                    super.onSkipToNext();
                    CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(7, MusicPlayerStatusManager.STATUS_CHANGE_BT).sendToTarget();
                }

                @Override // android.media.session.MediaSession.Callback
                @TargetApi(21)
                public void onSkipToPrevious() {
                    L.d(CustomAudioManager.TAG, "headset control onSkipToPrevious");
                    if (h0.k(CustomAudioManager.this.mContext).m().m0()) {
                        return;
                    }
                    super.onSkipToPrevious();
                    CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(8, MusicPlayerStatusManager.STATUS_CHANGE_BT).sendToTarget();
                }

                @Override // android.media.session.MediaSession.Callback
                @TargetApi(21)
                public void onStop() {
                    if (h0.k(CustomAudioManager.this.mContext).m().m0()) {
                        return;
                    }
                    super.onStop();
                    CustomAudioManager.this.mMediaPlayerHandler.obtainMessage(12, MusicPlayerStatusManager.STATUS_CHANGE_BT).sendToTarget();
                }
            });
        }
    }

    public void releaseRemoteClient() {
        MediaSession mediaSession = this.mMediaSession;
        if (mediaSession != null) {
            mediaSession.setActive(false);
            this.mMediaSession.release();
            this.mMediaSession = null;
        }
    }

    public void sendMusicState(int i7) {
        RemoteControlClient remoteControlClient;
        if (h0.k(this.mContext).m().m0() || (remoteControlClient = this.mRemoteControlClient) == null) {
            return;
        }
        remoteControlClient.setPlaybackState(i7);
    }

    public void sendPlayingAudioInfo(@NonNull AudioInfo audioInfo, long j7) {
        if (h0.k(this.mContext).m().m0()) {
            return;
        }
        L.d(TAG, "sendPlayingAudioInfo mRemoteControlClient = " + this.mRemoteControlClient);
        RemoteControlClient remoteControlClient = this.mRemoteControlClient;
        if (remoteControlClient != null) {
            try {
                RemoteControlClient.MetadataEditor metadataEditorEditMetadata = remoteControlClient.editMetadata(true);
                metadataEditorEditMetadata.putString(13, TextUtils.isEmpty(audioInfo.getArtist()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_artist) : audioInfo.getArtist());
                metadataEditorEditMetadata.putString(1, TextUtils.isEmpty(audioInfo.getAlbum()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_album) : audioInfo.getAlbum());
                metadataEditorEditMetadata.putString(2, TextUtils.isEmpty(audioInfo.getArtist()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_artist) : audioInfo.getArtist());
                metadataEditorEditMetadata.putString(7, TextUtils.isEmpty(audioInfo.getTitle()) ? this.mContext.getResources().getString(net.easyconn.carman.common.R.string.music_unknown_song) : audioInfo.getTitle());
                metadataEditorEditMetadata.putLong(9, j7);
                metadataEditorEditMetadata.apply();
            } catch (Throwable th) {
                L.e(TAG, th);
            }
        }
        updateMediaMetadata(audioInfo, j7);
    }

    @RequiresApi(api = 21)
    public void updatePlaybackPosition(long j7) {
        this.mPlayingPosition = j7;
        RemoteControlClient remoteControlClient = this.mRemoteControlClient;
        if (remoteControlClient != null) {
            remoteControlClient.setPlaybackState(3, j7, 1.0f);
        } else if (this.mMediaSession != null) {
            this.mMediaSession.setPlaybackState(new PlaybackState.Builder().setActions(1591L).setState(3, j7, 1.0f).build());
        }
    }

    @TargetApi(21)
    public void updatePlaybackState(int i7, long j7) {
        if (this.mMediaSession == null || h0.k(this.mContext).m().m0()) {
            return;
        }
        if (j7 <= 0) {
            j7 = this.mPlayingPosition;
        }
        this.mMediaSession.setPlaybackState(new PlaybackState.Builder().setActions(567L).setState(i7, j7, 1.0f).build());
    }
}
