package net.easyconn.carman.music.playing;

import com.spotify.protocol.client.ErrorCallback;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s implements ErrorCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpotifyMusicPlayingPresenter f56330a;

    public /* synthetic */ s(SpotifyMusicPlayingPresenter spotifyMusicPlayingPresenter) {
        this.f56330a = spotifyMusicPlayingPresenter;
    }

    @Override // com.spotify.protocol.client.ErrorCallback
    public final void onError(Throwable th) {
        this.f56330a.logError(th);
    }
}
