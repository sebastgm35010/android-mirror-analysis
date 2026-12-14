package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class EventsBuilder implements EventsBuilderInterface {
    protected long peer;

    private static class EventsBuilderPeerCleaner implements Runnable {
        private long peer;

        public EventsBuilderPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            EventsBuilder.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected EventsBuilder(long j7) {
        setPeer(j7);
    }

    @NonNull
    public static native Event buildErrorEvent(@NonNull EventPriority eventPriority, @NonNull String str, @NonNull String str2, boolean z6, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable HashMap<String, String> map);

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new EventsBuilderPeerCleaner(j7));
    }
}
