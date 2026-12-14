package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UserRecordsLayer {
    protected long peer;

    private static class UserRecordsLayerPeerCleaner implements Runnable {
        private long peer;

        public UserRecordsLayerPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserRecordsLayer.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    protected UserRecordsLayer(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new UserRecordsLayerPeerCleaner(j7));
    }

    public native void clear();

    @NonNull
    public native String name();

    public native void remove(@NonNull String str);

    public native void removeMulti(@NonNull List<String> list);

    public native void upsert(@NonNull UserRecord userRecord);

    public native void upsertMulti(@NonNull List<UserRecord> list);
}
