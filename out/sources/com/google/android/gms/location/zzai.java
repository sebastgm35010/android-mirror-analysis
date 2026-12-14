package com.google.android.gms.location;

/* JADX INFO: loaded from: classes3.dex */
public final class zzai {
    public static String zza(int i7) {
        if (i7 == 0) {
            return "THROTTLE_BACKGROUND";
        }
        if (i7 == 1) {
            return "THROTTLE_ALWAYS";
        }
        if (i7 == 2) {
            return "THROTTLE_NEVER";
        }
        throw new IllegalArgumentException();
    }
}
