package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes7.dex */
final class SearchCallbackNative implements SearchCallback {
    private long peer;

    private static class SearchCallbackPeerCleaner implements Runnable {
        private long peer;

        public SearchCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private SearchCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new SearchCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.search.internal.bindgen.SearchCallback
    public native void run(@NonNull SearchResponse searchResponse);
}
