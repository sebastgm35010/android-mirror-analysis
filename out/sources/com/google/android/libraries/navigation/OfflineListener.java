package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
public interface OfflineListener {

    public enum OfflineState {
        NONE,
        ONGOING,
        PAUSED,
        CANCELLING
    }

    void updateState(OfflineState offlineState, int i7);
}
