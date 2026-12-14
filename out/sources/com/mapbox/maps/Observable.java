package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Observable implements ObservableInterface {
    protected long peer;

    private static class ObservablePeerCleaner implements Runnable {
        private long peer;

        public ObservablePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Observable.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    protected Observable(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new ObservablePeerCleaner(j7));
    }

    @Override // com.mapbox.maps.ObservableInterface
    public native void subscribe(@NonNull Observer observer, @NonNull List<String> list);

    @Override // com.mapbox.maps.ObservableInterface
    public native void unsubscribe(@NonNull Observer observer);

    @Override // com.mapbox.maps.ObservableInterface
    public native void unsubscribe(@NonNull Observer observer, @NonNull List<String> list);
}
