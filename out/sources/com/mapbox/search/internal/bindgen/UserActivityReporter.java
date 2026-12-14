package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;

/* JADX INFO: loaded from: classes7.dex */
public class UserActivityReporter implements UserActivityReporterInterface {
    protected long peer;

    private static class UserActivityReporterPeerCleaner implements Runnable {
        private long peer;

        public UserActivityReporterPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserActivityReporter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    protected UserActivityReporter(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native UserActivityReporter getOrCreate(@NonNull UserActivityReporterOptions userActivityReporterOptions);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new UserActivityReporterPeerCleaner(j7));
    }

    @Override // com.mapbox.search.internal.bindgen.UserActivityReporterInterface
    public native void reportActivity(@NonNull String str);
}
