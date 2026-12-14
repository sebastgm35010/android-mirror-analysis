package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
final class MapRecorder {
    protected long peer;

    private static class MapRecorderPeerCleaner implements Runnable {
        private long peer;

        public MapRecorderPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapRecorder.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MapRecorder(Map map) {
        initialize(map);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(Map map);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MapRecorderPeerCleaner(j7));
    }

    public native String getPlaybackState();

    public native void replay(String str, int i7, double d7, PlaybackFinished playbackFinished);

    public native void startRecording();

    public native String stopRecording();

    public native void togglePauseReplay();

    protected MapRecorder(long j7) {
        setPeer(j7);
    }
}
