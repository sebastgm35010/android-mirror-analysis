package io.grpc.okhttp;

import io.grpc.okhttp.internal.framed.Settings;

/* JADX INFO: loaded from: classes7.dex */
class OkHttpSettingsUtil {
    public static final int INITIAL_WINDOW_SIZE = 7;
    public static final int MAX_CONCURRENT_STREAMS = 4;

    OkHttpSettingsUtil() {
    }

    public static int get(Settings settings, int i7) {
        return settings.get(i7);
    }

    public static boolean isSet(Settings settings, int i7) {
        return settings.isSet(i7);
    }

    public static void set(Settings settings, int i7, int i8) {
        settings.set(i7, 0, i8);
    }
}
