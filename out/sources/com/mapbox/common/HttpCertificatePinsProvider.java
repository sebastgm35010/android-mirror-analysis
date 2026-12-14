package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class HttpCertificatePinsProvider {
    protected long peer;

    private static class HttpCertificatePinsProviderPeerCleaner implements Runnable {
        private long peer;

        public HttpCertificatePinsProviderPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpCertificatePinsProvider.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected HttpCertificatePinsProvider(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    @Deprecated
    public static native HashMap<String, List<String>> getPins();

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new HttpCertificatePinsProviderPeerCleaner(j7));
    }
}
