package net.easyconn.carman.music.playing;

import java.util.List;
import net.easyconn.carman.music.callback.PlayingCallBack;
import net.easyconn.carman.music.modle.AudioInfo;

/* JADX INFO: loaded from: classes7.dex */
public interface IMusicPlaying {
    void collectAudio(boolean z6);

    AudioInfo getPlayingInfo();

    List<AudioInfo> getPlayingList();

    int getPlayingPosition();

    boolean isPlaying();

    void pause(String str);

    void play(int i7, String str);

    void play(String str);

    void play(AudioInfo audioInfo);

    void playNext(String str);

    void playPauseOrResume(String str);

    void playPrev(String str);

    void registerCallBack(PlayingCallBack playingCallBack);

    void resume(String str);

    void seek(int i7);

    void setPlayingList(List<AudioInfo> list);

    void switchPlayModel();

    void unRegisterCallBack(PlayingCallBack playingCallBack);
}
