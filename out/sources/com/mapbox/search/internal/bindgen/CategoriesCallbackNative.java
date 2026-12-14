package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class CategoriesCallbackNative implements CategoriesCallback {
    private long peer;

    private static class CategoriesCallbackPeerCleaner implements Runnable {
        private long peer;

        public CategoriesCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            CategoriesCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private CategoriesCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new CategoriesCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.search.internal.bindgen.CategoriesCallback
    public native void run(@NonNull Expected<Error, List<Category>> expected);
}
