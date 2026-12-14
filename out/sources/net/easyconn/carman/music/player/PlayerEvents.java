package net.easyconn.carman.music.player;

/* JADX INFO: loaded from: classes7.dex */
public interface PlayerEvents {
    public static final int ERROR_FORMAT_NOT_SUPPORT = -3;
    public static final int ERROR_HTTP_URL_INVALID = -2;
    public static final int ERROR_LOCAL_FILE_NOT_EXIST = -1;
    public static final int ERROR_UNKNOWN = -9999;

    void onBuffering(int i7);

    void onCompletion(long j7, long j8);

    void onError(int i7);

    void onLoading(boolean z6);

    void onPause();

    void onPlay();

    void onPlayUpdate(String str, int i7, long j7, long j8);

    void onResume();

    void onStart(long j7);

    void onStop();
}
