package net.easyconn.carman.music.playing;

import android.app.Application;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.client.ErrorCallback;
import com.spotify.protocol.client.Subscription;
import com.spotify.protocol.types.Empty;
import com.spotify.protocol.types.Image;
import com.spotify.protocol.types.LibraryState;
import com.spotify.protocol.types.ListItem;
import com.spotify.protocol.types.PlayerContext;
import com.spotify.protocol.types.PlayerState;
import com.spotify.protocol.types.Track;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.SpotifyMusicManager;
import net.easyconn.carman.music.callback.PlayingCallBack;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.modle.PlayModel;
import net.easyconn.carman.music.modle.ReadyPlayItem;
import net.easyconn.carman.music.utils.ImageCacheManager;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifyMusicPlayingPresenter implements IMusicPlaying, SpotifyMusicManager.OnSpotifyConnectedListener {
    public static final String PLAY_CONTINUE = "net.easyconn.carman.music.playing.SpotifyMusicPlayingPresenter.play_continue";
    public static final int REQUEST_CODE = 12201;
    private static final int RESET_PLAY_LOCK = -100;
    public static final int SUB_ITEM_LIMIT = 200;
    public static final int TRIAL_TIME = 30;
    private static long duration = 0;
    public static final boolean enableTrial = false;
    private static long playbackPosition;
    private static volatile SpotifyMusicPlayingPresenter presenter;
    private PlayingCallBack callBack;
    private String changeActionFrom;
    private PlayerState currentPlayerState;
    private PlayerContext mPlayerContext;

    @Nullable
    private OnSongChangeListener mSongChangeListener;
    private ListItem parentItem;
    private ReadyPlayItem readyPlayItem;
    private SpotifyAppRemote spotifyAppRemote;
    private final SpotifyMusicManager spotifyMusicManager;
    private PlayerState trackState;
    private final String TAG = "SpotifyMusicPlayingPersenter";
    private final ErrorCallback mErrorCallback = new s(this);
    private final Gson gson = new Gson();
    private PlayModel currentMode = PlayModel.Order;
    private final int mSecondMsgId = 12123;
    private boolean shouldInterrupted = true;
    private boolean showOnCurrentSong = true;
    private long surplusTime = 30;
    private final List<ListItem> playList = new ArrayList();
    private boolean playStateLocked = false;
    private final Handler progressHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: net.easyconn.carman.music.playing.d
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return this.f56314b.lambda$new$0(message);
        }
    });
    private int playPosition = -1;
    private final Subscription.EventCallback<PlayerContext> mPlayerContextEventCallback = new Subscription.EventCallback() { // from class: net.easyconn.carman.music.playing.e
        @Override // com.spotify.protocol.client.Subscription.EventCallback
        public final void onEvent(Object obj) {
            this.f56315a.lambda$new$2((PlayerContext) obj);
        }
    };
    private final CallResult.ResultCallback<LibraryState> mLibraryStateCallback = new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.f
        @Override // com.spotify.protocol.client.CallResult.ResultCallback
        public final void onResult(Object obj) {
            this.f56316a.lambda$new$3((LibraryState) obj);
        }
    };
    private final Subscription.EventCallback<PlayerState> mPlayerStateEventCallback = new Subscription.EventCallback() { // from class: net.easyconn.carman.music.playing.g
        @Override // com.spotify.protocol.client.Subscription.EventCallback
        public final void onEvent(Object obj) {
            this.f56317a.lambda$new$5((PlayerState) obj);
        }
    };

    public interface OnSongChangeListener {
        void onSongChange();
    }

    private SpotifyMusicPlayingPresenter() {
        SpotifyMusicManager spotifyMusicManager = SpotifyMusicManager.getInstance(x.a());
        this.spotifyMusicManager = spotifyMusicManager;
        spotifyMusicManager.getSpotifyAppRemote(this);
        doLoop(false);
    }

    private boolean checkPlayConditionAndToast() {
        return false;
    }

    private void checkSpotifyRemote() {
        if (this.spotifyAppRemote == null) {
            this.spotifyMusicManager.getSpotifyAppRemote(this);
        }
    }

    public static SpotifyMusicPlayingPresenter get() {
        if (presenter == null) {
            synchronized (SpotifyMusicPlayingPresenter.class) {
                try {
                    if (presenter == null) {
                        presenter = new SpotifyMusicPlayingPresenter();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return presenter;
    }

    public static long getPlaybackPosition() {
        return playbackPosition;
    }

    private void initPlayItem() {
        String string = SpUtil.getString(x.a(), "spotify_play_item", "");
        String string2 = SpUtil.getString(x.a(), "spotify_play_list", "");
        int i7 = SpUtil.getInt(x.a(), "spotify_play_position", -1);
        if (!TextUtils.isEmpty(string)) {
            this.parentItem = (ListItem) GsonUtils.fromJson(string, ListItem.class);
        }
        if (!TextUtils.isEmpty(string2)) {
            this.playList.clear();
            this.playList.addAll(Arrays.asList((ListItem[]) GsonUtils.fromJson(string2, ListItem[].class)));
        }
        if (i7 != -1) {
            this.playPosition = i7;
        }
        L.d("SpotifyMusicPlayingPersenter", "initPlayItem = " + this.parentItem + ", playList = " + this.playList.size() + ", position = " + this.playPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$collectAudio$18(Empty empty) {
        logMessage("addToLibrary " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$collectAudio$19(Empty empty) {
        logMessage("removeFromLibrary " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doLoop$1(PlayerState playerState) {
        logMessage("PlayerState data=" + playerState);
        playbackPosition = playerState.playbackPosition;
        Track track = playerState.track;
        duration = track.duration;
        setPosition(track.uri);
        savePlayPosition();
        PlayingCallBack playingCallBack = this.callBack;
        if (playingCallBack != null) {
            playingCallBack.playingProgress(duration, playbackPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$0(Message message) {
        int i7 = message.what;
        if (i7 == 12123) {
            doLoop(true);
        } else if (i7 == -100) {
            this.playStateLocked = false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(PlayerContext playerContext) {
        logMessage("mPlayerContextEventCallback " + this.gson.toJson(playerContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(LibraryState libraryState) {
        boolean z6 = libraryState.isAdded;
        logMessage("mLibraryStateCallback isAdded= " + z6);
        PlayingCallBack playingCallBack = this.callBack;
        if (playingCallBack != null) {
            playingCallBack.isCollected(this.trackState.track.uri, z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$4(PlayerState playerState, Bitmap bitmap) {
        ImageCacheManager.getInstance().put(playerState.track.uri, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(final PlayerState playerState) {
        OnSongChangeListener onSongChangeListener;
        this.currentPlayerState = playerState;
        logMessage("mPlayerStateEventCallback " + this.gson.toJson(playerState) + ", changeActionFrom = " + this.changeActionFrom);
        if (this.playStateLocked) {
            L.d("SpotifyMusicPlayingPersenter", "playStateLocked = true");
            return;
        }
        SpotifyMusicManager.onPlayStateChange(x.a(), !playerState.isPaused, this.changeActionFrom);
        this.changeActionFrom = null;
        playbackPosition = playerState.playbackPosition;
        int i7 = playerState.playbackOptions.repeatMode;
        if (i7 == 2) {
            PlayModel playModel = PlayModel.Order;
            this.currentMode = playModel;
            PlayingCallBack playingCallBack = this.callBack;
            if (playingCallBack != null) {
                playingCallBack.playingModel(playModel);
            }
        } else if (i7 == 1) {
            PlayModel playModel2 = PlayModel.Single;
            this.currentMode = playModel2;
            PlayingCallBack playingCallBack2 = this.callBack;
            if (playingCallBack2 != null) {
                playingCallBack2.playingModel(playModel2);
            }
        } else if (i7 == 0) {
            PlayModel playModel3 = PlayModel.Random;
            this.currentMode = playModel3;
            PlayingCallBack playingCallBack3 = this.callBack;
            if (playingCallBack3 != null) {
                playingCallBack3.playingModel(playModel3);
            }
        }
        PlayingCallBack playingCallBack4 = this.callBack;
        if (playingCallBack4 != null) {
            if (playerState.isPaused) {
                playingCallBack4.playingPause(false);
            } else {
                playingCallBack4.playingResume();
            }
        }
        Track track = playerState.track;
        if (track != null) {
            PlayerState playerState2 = this.trackState;
            if ((playerState2 == null || !TextUtils.equals(playerState2.track.uri, track.uri)) && (onSongChangeListener = this.mSongChangeListener) != null) {
                onSongChangeListener.onSongChange();
            }
            this.trackState = playerState;
            this.readyPlayItem = null;
            long j7 = playerState.track.duration;
            duration = j7;
            PlayingCallBack playingCallBack5 = this.callBack;
            if (playingCallBack5 != null) {
                playingCallBack5.playingLength(j7);
            }
            SpotifyAppRemote spotifyAppRemote = this.spotifyAppRemote;
            if (spotifyAppRemote != null) {
                spotifyAppRemote.getImagesApi().getImage(playerState.track.imageUri, Image.Dimension.LARGE).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.h
                    @Override // com.spotify.protocol.client.CallResult.ResultCallback
                    public final void onResult(Object obj) {
                        SpotifyMusicPlayingPresenter.lambda$new$4(playerState, (Bitmap) obj);
                    }
                }).setErrorCallback(this.mErrorCallback);
                this.spotifyAppRemote.getUserApi().getLibraryState(this.trackState.track.uri).setResultCallback(this.mLibraryStateCallback).setErrorCallback(this.mErrorCallback);
            }
            AudioInfo audioInfo = new AudioInfo();
            audioInfo.setAlbum(this.trackState.track.uri);
            audioInfo.setArtist(this.trackState.track.artist.name);
            audioInfo.setTitle(this.trackState.track.name);
            audioInfo.setEpisode(this.trackState.track.isEpisode);
            audioInfo.setPodcast(this.trackState.track.isPodcast);
            PlayingCallBack playingCallBack6 = this.callBack;
            if (playingCallBack6 != null) {
                playingCallBack6.playingBegin(audioInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pause$14(Empty empty) {
        logMessage("pause " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$play$6(Empty empty) {
        logMessage("play " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playContentIndex$7(CallResult.ResultCallback resultCallback, Empty empty) {
        logMessage("playNext play" + this.gson.toJson(empty));
        this.progressHandler.removeMessages(-100);
        this.playStateLocked = false;
        if (resultCallback != null) {
            resultCallback.onResult(empty);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playNext$8(Empty empty) {
        logMessage("playNext play" + this.gson.toJson(empty));
        this.progressHandler.removeMessages(-100);
        this.playStateLocked = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playNext$9(Empty empty) {
        logMessage("skipNext " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playPauseOrResume$12(Empty empty) {
        logMessage("resume " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playPauseOrResume$13(Empty empty) {
        logMessage("pause " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playPrev$10(Empty empty) {
        logMessage("skipPrevious play" + this.gson.toJson(empty));
        this.progressHandler.removeMessages(-100);
        this.playStateLocked = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playPrev$11(Empty empty) {
        logMessage("skipPrevious " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resume$15(Empty empty) {
        logMessage("skipPrevious play" + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resume$16(Empty empty) {
        logMessage("resume " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seek$17(Empty empty) {
        logMessage("seekToRelativePosition " + this.gson.toJson(empty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logError(Throwable th) {
        L.e("SpotifyMusicPlayingPersenter", "logError : " + Arrays.toString(th.getStackTrace()));
        String message = th.getMessage();
        try {
            if (TextUtils.isEmpty(message)) {
                return;
            }
            L.d("SpotifyMusicPlayingPersenter", "message1 = " + message);
            String strOptString = new JSONObject(message).optString(CrashHianalyticsData.MESSAGE);
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            strOptString.startsWith("Cannot skip song");
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logMessage(String str) {
        L.d("SpotifyMusicPlayingPersenter", "logMessage: " + str);
    }

    public static void resetPlaybackPosition() {
        playbackPosition = 0L;
    }

    private void savePlayPosition() {
        try {
            int i7 = SpUtil.getInt(x.a(), "spotify_play_position", -1);
            String string = SpUtil.getString(x.a(), "spotify_play_item", "");
            ListItem listItem = this.parentItem;
            String json = listItem != null ? GsonUtils.toJson(listItem) : null;
            int i8 = this.playPosition;
            boolean z6 = (i8 == i7 || i8 == -1 || TextUtils.equals(string, json)) ? false : true;
            ListItem listItem2 = this.parentItem;
            if (listItem2 == null || this.spotifyAppRemote == null || !z6) {
                return;
            }
            String json2 = GsonUtils.toJson(listItem2);
            String json3 = GsonUtils.toJson(this.playList);
            SpUtil.put(x.a(), "spotify_play_item", json2);
            SpUtil.put(x.a(), "spotify_play_list", json3);
            SpUtil.put(x.a(), "spotify_play_position", Integer.valueOf(this.playPosition));
            L.d("SpotifyMusicPlayingPersenter", "savePlayPosition = " + this.parentItem + ", playList = " + this.playList.size() + ", position = " + this.playPosition);
        } catch (Exception e7) {
            L.e("SpotifyMusicPlayingPersenter", "savePlayPosition error " + e7);
        }
    }

    private void setPosition(String str) {
        for (int i7 = 0; i7 < this.playList.size(); i7++) {
            ListItem listItem = this.playList.get(i7);
            if (listItem != null && str.equals(listItem.uri)) {
                this.playPosition = i7;
                L.d("SpotifyMusicPlayingPersenter", "play position = " + this.playPosition);
                return;
            }
        }
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void collectAudio(boolean z6) {
        SpotifyAppRemote spotifyAppRemote;
        checkSpotifyRemote();
        if (this.trackState == null || (spotifyAppRemote = this.spotifyAppRemote) == null) {
            return;
        }
        if (z6) {
            spotifyAppRemote.getUserApi().addToLibrary(this.trackState.track.uri).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.a
                @Override // com.spotify.protocol.client.CallResult.ResultCallback
                public final void onResult(Object obj) {
                    this.f56311a.lambda$collectAudio$18((Empty) obj);
                }
            }).setErrorCallback(this.mErrorCallback);
        } else {
            spotifyAppRemote.getUserApi().removeFromLibrary(this.trackState.track.uri).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.l
                @Override // com.spotify.protocol.client.CallResult.ResultCallback
                public final void onResult(Object obj) {
                    this.f56322a.lambda$collectAudio$19((Empty) obj);
                }
            }).setErrorCallback(this.mErrorCallback);
        }
    }

    public void doLoop(boolean z6) {
        SpotifyAppRemote spotifyAppRemote;
        this.progressHandler.removeMessages(12123);
        this.progressHandler.sendEmptyMessageDelayed(12123, 1000L);
        if (!z6) {
            L.d("SpotifyMusicPlayingPersenter", "doLoop:currentPlayerState=" + this.currentPlayerState + ", spotifyAppRemote=" + this.spotifyAppRemote);
        }
        PlayerState playerState = this.currentPlayerState;
        if (playerState == null || playerState.isPaused || (spotifyAppRemote = this.spotifyAppRemote) == null) {
            return;
        }
        spotifyAppRemote.getPlayerApi().getPlayerState().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.j
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56320a.lambda$doLoop$1((PlayerState) obj);
            }
        });
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public AudioInfo getPlayingInfo() {
        PlayerState playerState = this.trackState;
        if (playerState == null || playerState.track == null) {
            return null;
        }
        AudioInfo audioInfo = new AudioInfo();
        audioInfo.setPath(this.trackState.track.uri);
        audioInfo.setArtist(this.trackState.track.artist.name);
        audioInfo.setTitle(this.trackState.track.name);
        return audioInfo;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public List<AudioInfo> getPlayingList() {
        ArrayList arrayList = new ArrayList();
        if (this.trackState.track != null) {
            AudioInfo audioInfo = new AudioInfo();
            audioInfo.setPath(this.trackState.track.uri);
            audioInfo.setArtist(this.trackState.track.artist.name);
            audioInfo.setTitle(this.trackState.track.name);
            arrayList.add(audioInfo);
        }
        return arrayList;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public int getPlayingPosition() {
        PlayerState playerState = this.currentPlayerState;
        if (playerState == null) {
            return 0;
        }
        return (int) playerState.playbackPosition;
    }

    @Nullable
    public ReadyPlayItem getReadyPlayItem() {
        return this.readyPlayItem;
    }

    public SpotifyAppRemote getSpotifyAppRemote() {
        return this.spotifyAppRemote;
    }

    public long getSurplusTime() {
        return this.surplusTime;
    }

    public PlayerState getTrackState() {
        return this.trackState;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public boolean isPlaying() {
        PlayerState playerState = this.currentPlayerState;
        return (playerState == null || playerState.isPaused) ? false : true;
    }

    public boolean isSameSong() {
        PlayerState playerState;
        Track track;
        Track track2;
        PlayerState playerState2 = this.currentPlayerState;
        if (playerState2 == null || (playerState = this.trackState) == null || (track = playerState2.track) == null || (track2 = playerState.track) == null) {
            return false;
        }
        return TextUtils.equals(track.uri, track2.uri);
    }

    public boolean isShouldInterrupted() {
        return this.shouldInterrupted;
    }

    public boolean isShowOnCurrentSong() {
        return this.showOnCurrentSong;
    }

    @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
    public void onConnectFailure() {
        this.spotifyAppRemote = null;
    }

    public void onReceiveAudioFocusLossFromLocalMusic() {
        L.d("SpotifyMusicPlayingPersenter", "onReceiveAudioFocusLossFromLocalMusic currentPlayerState = " + this.currentPlayerState);
        PlayerState playerState = this.currentPlayerState;
        if (playerState == null || playerState.isPaused || this.spotifyAppRemote == null) {
            return;
        }
        this.changeActionFrom = "spotifyMusicFocusLossFromLocalMusic";
    }

    @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
    public void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6) {
        if (this.parentItem == null && this.playPosition == -1) {
            initPlayItem();
        }
        this.spotifyAppRemote = spotifyAppRemote;
        if (spotifyAppRemote != null) {
            spotifyAppRemote.getUserApi().getLibraryState("").setResultCallback(this.mLibraryStateCallback);
            this.spotifyAppRemote.getPlayerApi().subscribeToPlayerContext().setEventCallback(this.mPlayerContextEventCallback).setErrorCallback(this.mErrorCallback);
            this.spotifyAppRemote.getPlayerApi().subscribeToPlayerState().setEventCallback(this.mPlayerStateEventCallback).setLifecycleCallback(new Subscription.LifecycleCallback() { // from class: net.easyconn.carman.music.playing.SpotifyMusicPlayingPresenter.1
                @Override // com.spotify.protocol.client.Subscription.LifecycleCallback
                public void onStart() {
                    SpotifyMusicPlayingPresenter.this.logMessage("Event: start");
                }

                @Override // com.spotify.protocol.client.Subscription.LifecycleCallback
                public void onStop() {
                    SpotifyMusicPlayingPresenter.this.logMessage("Event: end");
                }
            }).setErrorCallback(new s(this));
        }
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void pause(String str) {
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null) {
            return;
        }
        this.changeActionFrom = str;
        L.i("SpotifyMusicPlayingPersenter", "pause  from=" + str);
        this.spotifyAppRemote.getPlayerApi().pause().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.p
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56327a.lambda$pause$14((Empty) obj);
            }
        }).setErrorCallback(this.mErrorCallback);
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void play(int i7, String str) {
    }

    public boolean playContentIndex(ListItem listItem, List<ListItem> list, int i7, final CallResult.ResultCallback<Object> resultCallback, ErrorCallback errorCallback, String str) {
        int i8;
        CallResult<Empty> callResultSkipToIndex;
        setSpotifyPlayingList(listItem, list, i7);
        checkSpotifyRemote();
        boolean z6 = false;
        if (this.spotifyAppRemote == null) {
            return false;
        }
        if (!NetUtils.isOpenNetWork(x.a())) {
            v.e(R.string.net_err_spotify);
            return false;
        }
        if (this.trackState == null) {
            L.e("SpotifyMusicPlayingPersenter", "trackState is null");
            return false;
        }
        if (checkPlayConditionAndToast()) {
            return false;
        }
        L.i("SpotifyMusicPlayingPersenter", "playContentIndex  from=" + str + ",playList = " + this.playList.size() + ", position = " + this.playPosition);
        this.changeActionFrom = str;
        if (!this.playList.isEmpty() && (i8 = this.playPosition) >= 0) {
            ListItem listItem2 = this.playList.get(i8);
            L.d("SpotifyMusicPlayingPersenter", "play = " + listItem2);
            if (listItem2 != null && listItem2.uri != null) {
                MusicPlayingManager.get().getLocalMusicPlaying().pause("spotify play");
                z6 = true;
                if (listItem == null) {
                    callResultSkipToIndex = this.spotifyAppRemote.getPlayerApi().play(listItem2.uri);
                } else {
                    this.playStateLocked = true;
                    this.progressHandler.sendEmptyMessageDelayed(-100, 5000L);
                    callResultSkipToIndex = this.playPosition > 0 ? this.spotifyAppRemote.getPlayerApi().skipToIndex(listItem.uri, this.playPosition - 1) : this.spotifyAppRemote.getContentApi().playContentItem(listItem);
                }
                callResultSkipToIndex.setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.m
                    @Override // com.spotify.protocol.client.CallResult.ResultCallback
                    public final void onResult(Object obj) {
                        this.f56323a.lambda$playContentIndex$7(resultCallback, (Empty) obj);
                    }
                }).setErrorCallback(errorCallback);
            }
        }
        return z6;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void playNext(String str) {
        int i7;
        CallResult<Empty> callResultPlayContentItem;
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null) {
            return;
        }
        if (!NetUtils.isOpenNetWork(x.a())) {
            v.e(R.string.net_err_spotify);
            return;
        }
        if (this.trackState == null) {
            L.e("SpotifyMusicPlayingPersenter", "trackState is null");
            return;
        }
        if (checkPlayConditionAndToast()) {
            return;
        }
        L.i("SpotifyMusicPlayingPersenter", "playNext  from=" + str + ",playList = " + this.playList.size() + ", position = " + this.playPosition);
        this.changeActionFrom = str;
        if (this.playList.size() > 0 && (i7 = this.playPosition) >= 0) {
            int i8 = i7 + 1;
            this.playPosition = i8;
            if (i8 > this.playList.size() - 1) {
                this.playPosition = 1;
            }
            ListItem listItem = this.playList.get(this.playPosition);
            L.d("SpotifyMusicPlayingPersenter", "playNext = " + listItem);
            if (listItem != null && listItem.uri != null) {
                if (this.parentItem == null) {
                    callResultPlayContentItem = this.spotifyAppRemote.getPlayerApi().play(listItem.uri);
                } else {
                    this.playStateLocked = true;
                    this.progressHandler.sendEmptyMessageDelayed(-100, 5000L);
                    callResultPlayContentItem = this.spotifyAppRemote.getContentApi().playContentItem(this.parentItem);
                    if (this.playPosition > 0) {
                        callResultPlayContentItem = this.spotifyAppRemote.getPlayerApi().skipToIndex(this.parentItem.uri, this.playPosition - 1);
                    }
                }
                callResultPlayContentItem.setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.b
                    @Override // com.spotify.protocol.client.CallResult.ResultCallback
                    public final void onResult(Object obj) {
                        this.f56312a.lambda$playNext$8((Empty) obj);
                    }
                }).setErrorCallback(this.mErrorCallback);
                return;
            }
        }
        this.spotifyAppRemote.getPlayerApi().skipNext().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.c
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56313a.lambda$playNext$9((Empty) obj);
            }
        }).setErrorCallback(this.mErrorCallback);
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void playPauseOrResume(String str) {
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null || checkPlayConditionAndToast()) {
            return;
        }
        L.i("SpotifyMusicPlayingPersenter", "playPauseOrResume  from=" + str);
        if (!this.currentPlayerState.isPaused) {
            this.spotifyAppRemote.getPlayerApi().pause().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.u
                @Override // com.spotify.protocol.client.CallResult.ResultCallback
                public final void onResult(Object obj) {
                    this.f56332a.lambda$playPauseOrResume$13((Empty) obj);
                }
            }).setErrorCallback(this.mErrorCallback);
        } else {
            if (!NetUtils.isOpenNetWork(x.a())) {
                v.e(R.string.net_err_spotify);
                return;
            }
            this.changeActionFrom = str;
            MusicPlayingManager.get().getLocalMusicPlaying().pause("spotify playPauseOrResume");
            this.spotifyAppRemote.getPlayerApi().resume().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.t
                @Override // com.spotify.protocol.client.CallResult.ResultCallback
                public final void onResult(Object obj) {
                    this.f56331a.lambda$playPauseOrResume$12((Empty) obj);
                }
            }).setErrorCallback(this.mErrorCallback);
        }
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void playPrev(String str) {
        int i7;
        CallResult<Empty> callResultPlayContentItem;
        Application applicationA = x.a();
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null) {
            return;
        }
        if (!NetUtils.isOpenNetWork(applicationA)) {
            v.e(R.string.net_err_spotify);
            return;
        }
        if (this.trackState == null) {
            L.e("SpotifyMusicPlayingPersenter", "trackState is null");
            return;
        }
        if (checkPlayConditionAndToast()) {
            return;
        }
        L.i("SpotifyMusicPlayingPersenter", "playPrev  from=" + str + ",playList = " + this.playList.size() + ", position = " + this.playPosition);
        this.changeActionFrom = str;
        if (!this.playList.isEmpty() && (i7 = this.playPosition) >= 0 && i7 < this.playList.size()) {
            int i8 = this.playPosition - 1;
            this.playPosition = i8;
            if (i8 <= 0) {
                this.playPosition = this.playList.size() - 1;
            }
            ListItem listItem = this.playList.get(this.playPosition);
            L.d("SpotifyMusicPlayingPersenter", "playPrev = " + listItem);
            if (listItem != null && listItem.uri != null) {
                if (this.parentItem == null) {
                    callResultPlayContentItem = this.spotifyAppRemote.getPlayerApi().play(listItem.uri);
                } else {
                    this.playStateLocked = true;
                    this.progressHandler.sendEmptyMessageDelayed(-100, 5000L);
                    callResultPlayContentItem = this.spotifyAppRemote.getContentApi().playContentItem(this.parentItem);
                    if (this.playPosition > 0) {
                        callResultPlayContentItem = this.spotifyAppRemote.getPlayerApi().skipToIndex(this.parentItem.uri, this.playPosition - 1);
                    }
                }
                callResultPlayContentItem.setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.q
                    @Override // com.spotify.protocol.client.CallResult.ResultCallback
                    public final void onResult(Object obj) {
                        this.f56328a.lambda$playPrev$10((Empty) obj);
                    }
                }).setErrorCallback(this.mErrorCallback);
                return;
            }
        }
        this.spotifyAppRemote.getPlayerApi().skipPrevious().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.r
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56329a.lambda$playPrev$11((Empty) obj);
            }
        }).setErrorCallback(this.mErrorCallback);
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void registerCallBack(PlayingCallBack playingCallBack) {
        if (playingCallBack == null) {
            return;
        }
        this.callBack = playingCallBack;
        checkSpotifyRemote();
        PlayerState playerState = this.trackState;
        if (playerState != null) {
            if (this.readyPlayItem != null) {
                AudioInfo audioInfo = new AudioInfo();
                audioInfo.setPath(this.readyPlayItem.uri);
                audioInfo.setTitle(this.readyPlayItem.title);
                this.callBack.playingBegin(audioInfo);
                this.callBack.playingProgress(duration, playbackPosition);
            } else if (playerState.track != null) {
                AudioInfo audioInfo2 = new AudioInfo();
                audioInfo2.setPath(this.trackState.track.uri);
                audioInfo2.setArtist(this.trackState.track.artist.name);
                audioInfo2.setTitle(this.trackState.track.name);
                audioInfo2.setEpisode(this.trackState.track.isEpisode);
                audioInfo2.setPodcast(this.trackState.track.isPodcast);
                this.callBack.playingBegin(audioInfo2);
                this.callBack.playingProgress(duration, playbackPosition);
            }
            if (this.currentPlayerState.isPaused) {
                this.callBack.playingPause(false);
            } else {
                this.callBack.playingResume();
            }
        }
    }

    public void releaseSpotify() {
        this.progressHandler.removeCallbacksAndMessages(null);
        SpotifyMusicManager spotifyMusicManager = this.spotifyMusicManager;
        if (spotifyMusicManager != null) {
            spotifyMusicManager.releaseSpotify();
        }
    }

    public void resetSurplusTime() {
        this.surplusTime = 30L;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void resume(String str) {
        int i7;
        if (!NetUtils.isOpenNetWork(x.a())) {
            v.e(R.string.net_err_spotify);
            return;
        }
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null) {
            return;
        }
        this.changeActionFrom = str;
        L.d("SpotifyMusicPlayingPersenter", "play = " + this.parentItem + ", playList = " + this.playList.size() + ", position = " + this.playPosition);
        if (this.playList.size() > 0 && (i7 = this.playPosition) >= 0 && i7 < this.playList.size()) {
            ListItem listItem = this.playList.get(this.playPosition);
            L.d("SpotifyMusicPlayingPersenter", "play = " + listItem);
            if (listItem != null && listItem.uri != null) {
                MusicPlayingManager.get().getLocalMusicPlaying().pause("spotify resume");
                this.spotifyAppRemote.getPlayerApi().resume().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.n
                    @Override // com.spotify.protocol.client.CallResult.ResultCallback
                    public final void onResult(Object obj) {
                        this.f56325a.lambda$resume$15((Empty) obj);
                    }
                }).setErrorCallback(this.mErrorCallback);
                return;
            }
        }
        L.i("SpotifyMusicPlayingPersenter", "resume  from=" + str);
        MusicPlayingManager.get().getLocalMusicPlaying().pause("spotify resume");
        this.spotifyAppRemote.getPlayerApi().resume().setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.o
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56326a.lambda$resume$16((Empty) obj);
            }
        }).setErrorCallback(this.mErrorCallback);
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void seek(int i7) {
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null) {
            return;
        }
        L.i("SpotifyMusicPlayingPersenter", "seek  relativePosition=" + i7 + ", changeActionFrom = " + this.changeActionFrom);
        this.changeActionFrom = null;
        this.spotifyAppRemote.getPlayerApi().seekToRelativePosition((long) i7).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.k
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56321a.lambda$seek$17((Empty) obj);
            }
        }).setErrorCallback(this.mErrorCallback);
    }

    public void setCurrentItem(ReadyPlayItem readyPlayItem) {
        this.readyPlayItem = readyPlayItem;
    }

    public void setOnSongChangeListener(@Nullable OnSongChangeListener onSongChangeListener) {
        this.mSongChangeListener = onSongChangeListener;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void setPlayingList(List<AudioInfo> list) {
    }

    public void setShowOnCurrentSong(boolean z6) {
        this.showOnCurrentSong = z6;
    }

    public void setSpotifyPlayingList(ListItem listItem, List<ListItem> list, int i7) {
        this.parentItem = listItem;
        this.playList.clear();
        this.playList.addAll(list);
        this.playPosition = i7;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void switchPlayModel() {
        SpotifyAppRemote spotifyAppRemote;
        L.i("SpotifyMusicPlayingPersenter", "switchPlayModel");
        if (this.currentPlayerState == null || (spotifyAppRemote = this.spotifyAppRemote) == null) {
            checkSpotifyRemote();
            return;
        }
        PlayModel playModel = this.currentMode;
        if (playModel == PlayModel.Order) {
            spotifyAppRemote.getPlayerApi().setRepeat(0);
        } else if (playModel == PlayModel.Single) {
            spotifyAppRemote.getPlayerApi().setRepeat(2);
        } else if (playModel == PlayModel.Random) {
            spotifyAppRemote.getPlayerApi().setRepeat(1);
        }
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void unRegisterCallBack(PlayingCallBack playingCallBack) {
        this.callBack = null;
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void play(String str) {
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null || this.trackState == null) {
            return;
        }
        L.d("SpotifyMusicPlayingPersenter", "play = " + this.parentItem + ", playList = " + this.playList.size() + ", position = " + this.playPosition);
        this.spotifyAppRemote.getPlayerApi().play(this.trackState.track.uri);
    }

    @Override // net.easyconn.carman.music.playing.IMusicPlaying
    public void play(AudioInfo audioInfo) {
        checkSpotifyRemote();
        if (this.spotifyAppRemote == null) {
            return;
        }
        L.i("SpotifyMusicPlayingPersenter", "play  audioInfo=" + this.gson.toJson(audioInfo) + ", changeActionFrom = " + this.changeActionFrom);
        this.changeActionFrom = null;
        MusicPlayingManager.get().getLocalMusicPlaying().pause("spotify play");
        this.spotifyAppRemote.getPlayerApi().play(audioInfo.getPath()).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.playing.i
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56319a.lambda$play$6((Empty) obj);
            }
        }).setErrorCallback(this.mErrorCallback);
    }
}
