package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class SdkInfoRegistryInterfaceNative implements SdkInfoRegistryInterface {
    protected long peer;

    private static class SdkInfoRegistryInterfacePeerCleaner implements Runnable {
        private long peer;

        public SdkInfoRegistryInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            SdkInfoRegistryInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public SdkInfoRegistryInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new SdkInfoRegistryInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.SdkInfoRegistryInterface
    @NonNull
    public native List<SdkInformation> getSdkInformation();

    @Override // com.mapbox.common.SdkInfoRegistryInterface
    public native void registerSdkInformation(@NonNull SdkInformation sdkInformation);
}
