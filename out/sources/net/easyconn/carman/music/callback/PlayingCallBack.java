package net.easyconn.carman.music.callback;

import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.modle.PlayModel;

/* JADX INFO: loaded from: classes7.dex */
public interface PlayingCallBack {
    void isCollected(String str, boolean z6);

    default void onTrialTime(long j7) {
    }

    void playingBegin(AudioInfo audioInfo);

    void playingLength(long j7);

    void playingModel(PlayModel playModel);

    void playingPause(boolean z6);

    void playingPosition(int i7);

    void playingProgress(long j7, long j8);

    void playingResume();
}
