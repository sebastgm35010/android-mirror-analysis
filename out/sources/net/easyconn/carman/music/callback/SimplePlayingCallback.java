package net.easyconn.carman.music.callback;

import androidx.annotation.NonNull;
import net.easyconn.carman.music.modle.PlayModel;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SimplePlayingCallback implements PlayingCallBack {
    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void isCollected(@NonNull String str, boolean z6) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingLength(long j7) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingModel(@NonNull PlayModel playModel) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingPause(boolean z6) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingPosition(int i7) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingProgress(long j7, long j8) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingResume() {
    }
}
