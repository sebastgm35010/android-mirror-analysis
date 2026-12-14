package net.easyconn.carman.music.playing;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l2.b0;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.music.CustomAudioManager;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.MusicServiceManager;
import net.easyconn.carman.music.callback.PlayingCallBack;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.modle.PlayModel;
import net.easyconn.carman.music.player.PlayerEvents;
import net.easyconn.carman.music.utils.MusicUtils;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MusicPlaying {
    private static final int MAX_DEEP = 5;
    private static final String TAG = "MusicPlaying";
    private static MusicPlaying musicPlaying;
    private int currentPosition;
    private Context mContext;
    private PlayModel playModel;
    private AudioInfo playingInfo;
    private List<AudioInfo> playingList;
    private PlayerEvents playerEvents = new PlayerEvents() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1
        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onBuffering(int i7) {
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onCompletion(long j7, long j8) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.6
                @Override // java.lang.Runnable
                public void run() {
                    MusicPlaying.this.autoPlayNext(5);
                }
            });
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onError(final int i7) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.7
                @Override // java.lang.Runnable
                public void run() {
                    b0.a(MusicPlaying.this.mContext, MusicPlaying.this.playingInfo.getPath());
                    b0.i(MusicPlaying.this.mContext, "SP_PLAYING_LIST", GsonUtils.toJson(MusicPlaying.this.playingList));
                    int i8 = i7;
                    if (i8 != -3) {
                        if (i8 == -1) {
                            MusicPlaying.this.autoPlayNext(5);
                            return;
                        } else {
                            v.h(MusicPlaying.this.mContext, MusicPlaying.this.mContext.getString(R.string.music_error));
                            return;
                        }
                    }
                    v.h(MusicPlaying.this.mContext, MusicPlaying.this.mContext.getString(R.string.playing_error_format_not_support));
                    if (MusicPlaying.this.playingList == null || MusicPlaying.this.playingList.size() <= 1) {
                        L.e(MusicPlaying.TAG, "onError break auto play");
                    } else {
                        MusicPlaying.this.autoPlayNext(5);
                    }
                }
            });
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onLoading(boolean z6) {
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onPause() {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.4
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = MusicPlaying.this.callBackList.iterator();
                    while (it.hasNext()) {
                        ((PlayingCallBack) it.next()).playingPause(false);
                    }
                }
            });
            CustomAudioManager.get().updatePlaybackState(2, -1L);
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onPlay() {
            L.d(MusicPlaying.TAG, "=====onPlay====");
            int iD = b0.d(MusicPlaying.this.mContext, "SP_PLAYING_INFO_PERCENT", 0);
            long jE = b0.e(MusicPlaying.this.mContext, "SP_PLAYING_INFO_CURRENT_TMS", 0L);
            if (iD > 0 && iD < 100) {
                MusicServiceManager.get().seekTo(jE);
            }
            onResume();
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onPlayUpdate(String str, final int i7, final long j7, long j8) {
            if (MusicPlaying.this.playingInfo == null) {
                L.e(MusicPlaying.TAG, "playingInfo is null");
                return;
            }
            if (str == null) {
                MusicPlaying.this.autoPlayNext(5);
                return;
            }
            if (!new File(str).exists()) {
                L.ps(MusicPlaying.TAG, "local file not exist, stop playing");
                MusicPlaying.this.autoPlayNext(5);
                return;
            }
            if (j8 <= 0) {
                j8 = MusicPlaying.this.playingInfo.getDuration();
            }
            final long j9 = j8;
            b0.i(MusicPlaying.this.mContext, "SP_PLAYING_INFO_PERCENT", Integer.valueOf(i7));
            b0.i(MusicPlaying.this.mContext, "SP_PLAYING_INFO_CURRENT_TMS", Long.valueOf(j7));
            b0.i(MusicPlaying.this.mContext, "SP_PLAYING_INFO_TOTAL_TMS", Long.valueOf(j9));
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.3
                @Override // java.lang.Runnable
                public void run() {
                    for (PlayingCallBack playingCallBack : MusicPlaying.this.callBackList) {
                        playingCallBack.playingProgress(j7, i7);
                        playingCallBack.playingLength(j9);
                    }
                }
            });
            if (MusicServiceManager.get().isPlaying()) {
                CustomAudioManager.get().updatePlaybackPosition(j7);
            }
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onResume() {
            StringBuilder sb = new StringBuilder();
            sb.append("=====onResume====");
            sb.append(MusicPlaying.this.playingInfo.getPlayerDuration() > 0 ? MusicPlaying.this.playingInfo.getPlayerDuration() : MusicPlaying.this.playingInfo.getDuration());
            sb.append("===========");
            L.d(MusicPlaying.TAG, sb.toString());
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = MusicPlaying.this.callBackList.iterator();
                    while (it.hasNext()) {
                        ((PlayingCallBack) it.next()).playingResume();
                    }
                }
            });
            if (MusicPlaying.this.playingInfo.getPlayerDuration() > 0) {
                CustomAudioManager.get().sendPlayingAudioInfo(MusicPlaying.this.playingInfo, MusicPlaying.this.playingInfo.getPlayerDuration());
            } else {
                CustomAudioManager.get().sendPlayingAudioInfo(MusicPlaying.this.playingInfo, MusicPlaying.this.playingInfo.getDuration());
            }
            CustomAudioManager.get().updatePlaybackState(3, MusicServiceManager.get().getCurrentPosition());
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onStart(final long j7) {
            StringBuilder sb = new StringBuilder();
            sb.append("=====onStart====");
            sb.append(j7 > 0 ? j7 : MusicPlaying.this.playingInfo.getDuration());
            sb.append("===========");
            L.d(MusicPlaying.TAG, sb.toString());
            if (b0.d(MusicPlaying.this.mContext, "SP_PLAYING_INFO_PERCENT", 0) == 0) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (PlayingCallBack playingCallBack : MusicPlaying.this.callBackList) {
                            playingCallBack.playingLength(j7);
                            playingCallBack.playingProgress(0L, 0L);
                        }
                    }
                });
            }
            if (j7 <= 0) {
                CustomAudioManager.get().sendPlayingAudioInfo(MusicPlaying.this.playingInfo, MusicPlaying.this.playingInfo.getDuration());
            } else {
                MusicPlaying.this.playingInfo.setPlayerDuration(j7);
                CustomAudioManager.get().sendPlayingAudioInfo(MusicPlaying.this.playingInfo, j7);
            }
        }

        @Override // net.easyconn.carman.music.player.PlayerEvents
        public void onStop() {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.playing.MusicPlaying.1.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = MusicPlaying.this.callBackList.iterator();
                    while (it.hasNext()) {
                        ((PlayingCallBack) it.next()).playingPause(false);
                    }
                }
            });
            CustomAudioManager.get().updatePlaybackState(1, -1L);
        }
    };
    private List<Integer> randomPositionList = new ArrayList();
    private List<PlayingCallBack> callBackList = new ArrayList();

    private MusicPlaying() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoPlayNext(int i7) {
        List<AudioInfo> list;
        int i8;
        L.d(TAG, "=====autoPlayNext====");
        if (i7 == 0 || (list = this.playingList) == null || list.isEmpty()) {
            return;
        }
        clearCacheFromSp(this.mContext);
        PlayModel playModel = this.playModel;
        if (playModel == PlayModel.Order) {
            i8 = this.currentPosition + 1 <= this.playingList.size() - 1 ? this.currentPosition + 1 : 0;
            this.currentPosition = i8;
            startPlay(this.playingList.get(i8), MusicPlayerStatusManager.STATUS_CHANGE_AUTO_PLAYING, true, i7 - 1);
        } else if (playModel == PlayModel.Single) {
            startPlay(this.playingList.get(this.currentPosition), MusicPlayerStatusManager.STATUS_CHANGE_AUTO_PLAYING, true, i7 - 1);
        } else if (playModel == PlayModel.Random) {
            i8 = this.currentPosition + 1 <= this.playingList.size() - 1 ? this.currentPosition + 1 : 0;
            this.currentPosition = i8;
            startPlay(this.playingList.get(this.randomPositionList.get(i8).intValue()), MusicPlayerStatusManager.STATUS_CHANGE_AUTO_PLAYING, true, i7 - 1);
        }
    }

    private boolean checkPlayConditionAndToast() {
        return false;
    }

    private void clearCacheFromSp(Context context) {
        b0.j(context, "SP_PLAYING_INFO_PERCENT");
        b0.j(context, "SP_PLAYING_INFO_CURRENT_TMS");
        b0.j(context, "SP_PLAYING_INFO_TOTAL_TMS");
    }

    public static synchronized MusicPlaying get() {
        try {
            if (musicPlaying == null) {
                synchronized (MusicPlaying.class) {
                    try {
                        if (musicPlaying == null) {
                            musicPlaying = new MusicPlaying();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return musicPlaying;
    }

    private void initCacheFromSp(Context context) {
        if (this.playingInfo == null) {
            this.playingInfo = (AudioInfo) GsonUtils.fromJson(b0.h(this.mContext, "SP_PLAYING_INFO", ""), AudioInfo.class);
        }
        this.currentPosition = b0.d(this.mContext, "SP_PLAYING_INFO_POSITION", 0);
        int iD = b0.d(this.mContext, "SP_PLAYING_MODEL", 0);
        if (iD == 0) {
            this.playModel = PlayModel.Order;
        } else if (iD == 1) {
            this.playModel = PlayModel.Single;
        } else if (iD == 2) {
            this.playModel = PlayModel.Random;
        }
        String strH = b0.h(this.mContext, "SP_PLAYING_RANDOM_LIST", "");
        if (strH == null || strH.length() <= 0) {
            return;
        }
        this.randomPositionList = GsonUtils.parseArray(strH, Integer.class);
    }

    private void startPlay(AudioInfo audioInfo, String str, boolean z6, int i7) {
        L.d(TAG, "=====startPlay====" + audioInfo.getTitle());
        if (!b0.b(this.mContext, audioInfo.getPath())) {
            v.j(this.mContext.getString(R.string.playing_error_format_not_support));
            if (z6) {
                autoPlayNext(i7);
                return;
            } else {
                manualPlayPrev(str, i7);
                return;
            }
        }
        this.playingInfo = audioInfo;
        if (!MusicPlayerStatusManager.getInstance(this.mContext).requestMusicAudioFocus()) {
            MusicPlayerStatusManager.setOriginalPlaying(false, MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS);
            return;
        }
        MusicPlayingManager.get().getSpotifyMusicPlaying().onReceiveAudioFocusLossFromLocalMusic();
        CustomAudioManager.get().initRemoteControl();
        MusicServiceManager.get().play(this.playingInfo, str);
        b0.i(this.mContext, "SP_PLAYING_INFO", GsonUtils.toJson(audioInfo));
        b0.i(this.mContext, "SP_PLAYING_INFO_POSITION", Integer.valueOf(this.currentPosition));
        for (PlayingCallBack playingCallBack : this.callBackList) {
            playingCallBack.playingBegin(this.playingInfo);
            playingCallBack.playingPosition(getCurrentPlayingPosition());
        }
    }

    protected int getCurrentPlayingPosition() {
        PlayModel playModel = this.playModel;
        if (playModel == PlayModel.Order || playModel == PlayModel.Single) {
            return this.currentPosition;
        }
        return playModel == PlayModel.Random ? this.randomPositionList.get(this.currentPosition).intValue() : this.currentPosition;
    }

    public AudioInfo getPlayingInfo() {
        return this.playingInfo;
    }

    public List<AudioInfo> getPlayingList() {
        return this.playingList == null ? new ArrayList() : new ArrayList(this.playingList);
    }

    protected void init(Context context) {
        this.mContext = context;
        MusicServiceManager.get().setPlayEvents(this.playerEvents);
        initCacheFromSp(context);
    }

    protected void manualPlayNext(String str) {
        int i7;
        L.d(TAG, "=====manualPlayNext====" + str);
        List<AudioInfo> list = this.playingList;
        if (list == null || list.size() == 0 || checkPlayConditionAndToast()) {
            return;
        }
        clearCacheFromSp(this.mContext);
        PlayModel playModel = this.playModel;
        if (playModel == PlayModel.Order || playModel == PlayModel.Single) {
            i7 = this.currentPosition + 1 <= this.playingList.size() - 1 ? this.currentPosition + 1 : 0;
            this.currentPosition = i7;
            startPlay(this.playingList.get(i7), str, true, 5);
        } else if (playModel == PlayModel.Random) {
            i7 = this.currentPosition + 1 <= this.playingList.size() - 1 ? this.currentPosition + 1 : 0;
            this.currentPosition = i7;
            startPlay(this.playingList.get(this.randomPositionList.get(i7).intValue()), str, true, 5);
        }
    }

    protected void manualPlayPrev(String str, int i7) {
        L.d(TAG, "=====manualPlayPrev====" + str + "====" + i7);
        List<AudioInfo> list = this.playingList;
        if (list == null || list.size() == 0) {
            return;
        }
        if (i7 == 0) {
            L.e(TAG, "max deep !");
            return;
        }
        clearCacheFromSp(this.mContext);
        PlayModel playModel = this.playModel;
        if (playModel == PlayModel.Order || playModel == PlayModel.Single) {
            int size = this.currentPosition;
            if (size - 1 < 0) {
                size = this.playingList.size();
            }
            int i8 = size - 1;
            this.currentPosition = i8;
            startPlay(this.playingList.get(i8), str, false, i7 - 1);
            return;
        }
        if (playModel == PlayModel.Random) {
            int size2 = this.currentPosition;
            if (size2 - 1 < 0) {
                size2 = this.playingList.size();
            }
            int i9 = size2 - 1;
            this.currentPosition = i9;
            startPlay(this.playingList.get(this.randomPositionList.get(i9).intValue()), str, false, i7 - 1);
        }
    }

    protected void play(int i7, String str) {
        List<AudioInfo> list = this.playingList;
        if (list == null || list.size() == 0 || i7 > this.playingList.size() - 1 || i7 < 0 || checkPlayConditionAndToast()) {
            return;
        }
        clearCacheFromSp(this.mContext);
        PlayModel playModel = this.playModel;
        if (playModel == PlayModel.Order || playModel == PlayModel.Single) {
            this.currentPosition = i7;
            startPlay(this.playingList.get(i7), str, true, 5);
        } else {
            int iIndexOf = this.randomPositionList.indexOf(Integer.valueOf(i7));
            this.currentPosition = iIndexOf;
            startPlay(this.playingList.get(this.randomPositionList.get(iIndexOf).intValue()), str, true, 5);
        }
    }

    protected void playPause(String str) {
        if (this.playingInfo == null) {
            L.e(TAG, "PlayPause is error because playingInfo is null. from " + str);
            return;
        }
        boolean zIsContainInfo = MusicServiceManager.get().isContainInfo();
        L.d(TAG, "playPause isContainInfo=" + zIsContainInfo + ", isOriginalPlaying=" + MusicPlayerStatusManager.isOriginalPlaying() + " ,from=" + str);
        if (zIsContainInfo) {
            MusicServiceManager.get().pause(str);
        }
    }

    protected void playPauseOrResume(String str) {
        List<AudioInfo> list = this.playingList;
        if (list == null || list.size() == 0 || checkPlayConditionAndToast()) {
            return;
        }
        if (this.playingInfo == null) {
            play(this.currentPosition, str);
            return;
        }
        if (!MusicServiceManager.get().isContainInfo()) {
            startPlay(this.playingInfo, str, true, 5);
            return;
        }
        if (MusicPlayerStatusManager.isOriginalPlaying()) {
            MusicServiceManager.get().pause(str);
            return;
        }
        if (!MusicPlayerStatusManager.getInstance(this.mContext).requestMusicAudioFocus()) {
            MusicPlayerStatusManager.setOriginalPlaying(false, MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS);
            this.playerEvents.onPause();
        } else {
            MusicPlayingManager.get().getSpotifyMusicPlaying().onReceiveAudioFocusLossFromLocalMusic();
            CustomAudioManager.get().initRemoteControl();
            MusicServiceManager.get().resume(str);
        }
    }

    protected void playResume(String str) {
        if (checkPlayConditionAndToast() || this.playingInfo == null) {
            return;
        }
        if (!MusicServiceManager.get().isContainInfo()) {
            play(str);
            return;
        }
        if (!MusicPlayerStatusManager.getInstance(this.mContext).requestMusicAudioFocus()) {
            MusicPlayerStatusManager.setOriginalPlaying(false, MusicPlayerStatusManager.STATUS_CHANGE_AUDIOFOCUS);
            this.playerEvents.onPause();
        } else {
            MusicPlayingManager.get().getSpotifyMusicPlaying().onReceiveAudioFocusLossFromLocalMusic();
            CustomAudioManager.get().initRemoteControl();
            MusicServiceManager.get().resume(str);
        }
    }

    public void registerCallBack(PlayingCallBack playingCallBack) {
        if (!this.callBackList.contains(playingCallBack)) {
            this.callBackList.add(playingCallBack);
        }
        for (PlayingCallBack playingCallBack2 : this.callBackList) {
            AudioInfo audioInfo = this.playingInfo;
            if (audioInfo != null) {
                playingCallBack2.playingBegin(audioInfo);
            }
            long jE = b0.e(this.mContext, "SP_PLAYING_INFO_TOTAL_TMS", 0L);
            long jE2 = b0.e(this.mContext, "SP_PLAYING_INFO_CURRENT_TMS", 0L);
            int iD = b0.d(this.mContext, "SP_PLAYING_INFO_PERCENT", 0);
            playingCallBack2.playingLength(jE);
            playingCallBack2.playingProgress(jE2, iD);
            playingCallBack2.playingModel(this.playModel);
        }
    }

    protected void seek(int i7) {
        MusicServiceManager.get().seek(i7);
    }

    public void setPlayingList(List<AudioInfo> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("setPlayingList: ");
        sb.append(list != null ? list.size() : 0);
        L.d(TAG, sb.toString());
        this.playingList = list;
        if (list == null || list.size() == 0) {
            this.playingInfo = null;
            this.currentPosition = 0;
            this.playModel = PlayModel.Order;
            List<Integer> list2 = this.randomPositionList;
            if (list2 != null) {
                list2.clear();
            }
            clearCacheFromSp(this.mContext);
            b0.j(this.mContext, "SP_PLAYING_INFO");
            b0.j(this.mContext, "SP_PLAYING_RANDOM_LIST");
            b0.j(this.mContext, "SP_PLAYING_LIST");
            b0.j(this.mContext, "SP_PLAYING_MODEL");
            return;
        }
        if (this.playingInfo == null) {
            this.playingInfo = list.get(0);
        } else {
            int i7 = -1;
            boolean z6 = false;
            for (int i8 = 0; i8 < list.size(); i8++) {
                if (list.get(i8).getPath().equalsIgnoreCase(this.playingInfo.getPath())) {
                    i7 = i8;
                    z6 = true;
                }
            }
            if (z6) {
                PlayModel playModel = this.playModel;
                if (playModel == PlayModel.Order || playModel == PlayModel.Single) {
                    this.currentPosition = i7;
                } else if (playModel == PlayModel.Random && !GsonUtils.toJson(list).equalsIgnoreCase(b0.h(this.mContext, "SP_PLAYING_LIST", ""))) {
                    List<Integer> randoms = MusicUtils.INSTANCE.getRandoms(0, list.size() - 1, this.currentPosition, list.size());
                    this.randomPositionList = randoms;
                    b0.i(this.mContext, "SP_PLAYING_RANDOM_LIST", GsonUtils.toJson(randoms));
                }
            } else {
                PlayModel playModel2 = this.playModel;
                if (playModel2 == PlayModel.Order || playModel2 == PlayModel.Single) {
                    this.playingInfo = list.get(0);
                    this.currentPosition = 0;
                    clearCacheFromSp(this.mContext);
                } else if (playModel2 == PlayModel.Random) {
                    this.playingInfo = list.get(0);
                    this.currentPosition = 0;
                    clearCacheFromSp(this.mContext);
                    List<Integer> randoms2 = MusicUtils.INSTANCE.getRandoms(0, list.size() - 1, this.currentPosition, list.size());
                    this.randomPositionList = randoms2;
                    b0.i(this.mContext, "SP_PLAYING_RANDOM_LIST", GsonUtils.toJson(randoms2));
                }
            }
        }
        b0.i(this.mContext, "SP_PLAYING_LIST", GsonUtils.toJson(list));
    }

    protected void switchPlayModel() {
        PlayModel playModel = this.playModel;
        PlayModel playModel2 = PlayModel.Order;
        if (playModel == playModel2) {
            this.playModel = PlayModel.Single;
        } else if (playModel == PlayModel.Single) {
            this.playModel = PlayModel.Random;
            List<Integer> randoms = MusicUtils.INSTANCE.getRandoms(0, this.playingList.size() - 1, this.currentPosition, this.playingList.size());
            this.randomPositionList = randoms;
            b0.i(this.mContext, "SP_PLAYING_RANDOM_LIST", GsonUtils.toJson(randoms));
        } else if (playModel == PlayModel.Random) {
            this.playModel = playModel2;
            List<Integer> list = this.randomPositionList;
            if (list != null && list.size() != 0) {
                if (this.currentPosition < this.randomPositionList.size()) {
                    this.currentPosition = this.randomPositionList.get(this.currentPosition).intValue();
                } else {
                    this.currentPosition = 0;
                }
                b0.i(this.mContext, "SP_PLAYING_INFO_POSITION", Integer.valueOf(this.currentPosition));
            }
        }
        Iterator<PlayingCallBack> it = this.callBackList.iterator();
        while (it.hasNext()) {
            it.next().playingModel(this.playModel);
        }
        b0.i(this.mContext, "SP_PLAYING_MODEL", Integer.valueOf(this.playModel.getValue()));
    }

    public void unRegisterCallBack(PlayingCallBack playingCallBack) {
        if (this.callBackList.contains(playingCallBack)) {
            this.callBackList.remove(playingCallBack);
        }
    }

    protected void play(String str) {
        AudioInfo audioInfo = this.playingInfo;
        if (audioInfo != null) {
            startPlay(audioInfo, str, true, 5);
        }
    }

    protected void manualPlayPrev(String str) {
        L.d(TAG, "=====manualPlayPrev====" + str);
        List<AudioInfo> list = this.playingList;
        if (list == null || list.size() == 0 || checkPlayConditionAndToast()) {
            return;
        }
        clearCacheFromSp(this.mContext);
        PlayModel playModel = this.playModel;
        if (playModel != PlayModel.Order && playModel != PlayModel.Single) {
            if (playModel == PlayModel.Random) {
                int size = this.currentPosition;
                if (size - 1 < 0) {
                    size = this.playingList.size();
                }
                int i7 = size - 1;
                this.currentPosition = i7;
                startPlay(this.playingList.get(this.randomPositionList.get(i7).intValue()), str, false, 5);
                return;
            }
            return;
        }
        int size2 = this.currentPosition;
        if (size2 - 1 < 0) {
            size2 = this.playingList.size();
        }
        int i8 = size2 - 1;
        this.currentPosition = i8;
        startPlay(this.playingList.get(i8), str, false, 5);
    }
}
