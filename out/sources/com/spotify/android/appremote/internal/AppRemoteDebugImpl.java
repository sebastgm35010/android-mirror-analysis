package com.spotify.android.appremote.internal;

import android.util.Log;
import com.google.errorprone.annotations.FormatMethod;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.Debug;

/* JADX INFO: loaded from: classes7.dex */
public class AppRemoteDebugImpl implements Debug.Logger, Debug.Assertion {
    private static final String SPOTIFY_APP_REMOTE = "SPOTIFY_APP_REMOTE";

    @Override // com.spotify.protocol.client.Debug.Assertion
    public void assertTrue(boolean z6, String str) {
        if (SpotifyAppRemote.isDebugMode() && !z6) {
            throw new AssertionError(str);
        }
    }

    @Override // com.spotify.protocol.client.Debug.Logger
    @FormatMethod
    public void d(Throwable th, String str, Object... objArr) {
        if (SpotifyAppRemote.isDebugMode()) {
            Log.d(SPOTIFY_APP_REMOTE, String.format(str, objArr), th);
        }
    }

    @Override // com.spotify.protocol.client.Debug.Logger
    @FormatMethod
    public void e(Throwable th, String str, Object... objArr) {
        Log.e(SPOTIFY_APP_REMOTE, String.format(str, objArr), th);
    }

    @Override // com.spotify.protocol.client.Debug.Logger
    @FormatMethod
    public void e(String str, Object... objArr) {
        e(null, str, objArr);
    }

    @Override // com.spotify.protocol.client.Debug.Logger
    @FormatMethod
    public void d(String str, Object... objArr) {
        d(null, str, objArr);
    }
}
