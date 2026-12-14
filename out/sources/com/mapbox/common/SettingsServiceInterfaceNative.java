package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;

/* JADX INFO: loaded from: classes5.dex */
final class SettingsServiceInterfaceNative implements SettingsServiceInterface {
    protected long peer;

    private static class SettingsServiceInterfacePeerCleaner implements Runnable {
        private long peer;

        public SettingsServiceInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            SettingsServiceInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public SettingsServiceInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new SettingsServiceInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native Expected<String, None> erase(String str);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native Expected<String, Value> get(String str);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native Expected<String, Value> get(String str, Value value);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native Expected<String, Boolean> has(String str);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native int registerObserver(String str, OnValueChanged onValueChanged);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native Expected<String, None> set(String str, Value value);

    @Override // com.mapbox.common.SettingsServiceInterface
    public native void unregisterObserver(int i7);
}
