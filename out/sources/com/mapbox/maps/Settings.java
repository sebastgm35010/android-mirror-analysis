package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class Settings {
    protected long peer;

    private static class SettingsPeerCleaner implements Runnable {
        private long peer;

        public SettingsPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Settings.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    protected Settings(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    public static native Value get(String str);

    public static native void set(String str, Value value);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new SettingsPeerCleaner(j7));
    }
}
