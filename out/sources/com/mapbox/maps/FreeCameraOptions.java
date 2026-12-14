package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class FreeCameraOptions {
    protected long peer;

    private static class FreeCameraOptionsPeerCleaner implements Runnable {
        private long peer;

        public FreeCameraOptionsPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            FreeCameraOptions.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    protected FreeCameraOptions(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new FreeCameraOptionsPeerCleaner(j7));
    }

    long getNativePtr() {
        return this.peer;
    }

    @Nullable
    public native Vec4 getOrientation();

    @Nullable
    public native Vec3 getPosition();

    public native void lookAtPoint(@NonNull Point point);

    public native void lookAtPoint(@NonNull Point point, double d7);

    public native void lookAtPoint(@NonNull Point point, double d7, @NonNull Vec3 vec3);

    public native void setLocation(@NonNull Point point, double d7);

    public native void setOrientation(@Nullable Vec4 vec4);

    public native void setPitchBearing(double d7, double d8);

    public native void setPosition(@Nullable Vec3 vec3);
}
