package com.google.android.libraries.navigation.internal.adh;

import com.google.android.exoplayer2.analytics.AnalyticsListener;

/* JADX INFO: loaded from: classes4.dex */
final class en {
    public static void a(byte b7, byte b8, byte b9, byte b10, char[] cArr, int i7) throws cc {
        if (i(b8) || (((b7 << 28) + (b8 + 112)) >> 30) != 0 || i(b9) || i(b10)) {
            throw new cc("Protocol message had invalid UTF-8.");
        }
        int iH = ((b7 & 7) << 18) | (h(b8) << 12) | (h(b9) << 6) | h(b10);
        cArr[i7] = (char) ((iH >>> 10) + 55232);
        cArr[i7 + 1] = (char) ((iH & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
    }

    public static void b(byte b7, char[] cArr, int i7) {
        cArr[i7] = (char) b7;
    }

    public static void c(byte b7, byte b8, byte b9, char[] cArr, int i7) throws cc {
        if (!i(b8)) {
            if (b7 != -32) {
                if ((b7 == -19 || b8 < -96) && !i(b9)) {
                    cArr[i7] = (char) (((b7 & 15) << 12) | (h(b8) << 6) | h(b9));
                    return;
                }
            } else if (b8 >= -96) {
                b7 = -32;
                if (b7 == -19) {
                    cArr[i7] = (char) (((b7 & 15) << 12) | (h(b8) << 6) | h(b9));
                    return;
                } else {
                    cArr[i7] = (char) (((b7 & 15) << 12) | (h(b8) << 6) | h(b9));
                    return;
                }
            }
        }
        throw new cc("Protocol message had invalid UTF-8.");
    }

    public static void d(byte b7, byte b8, char[] cArr, int i7) throws cc {
        if (b7 < -62 || i(b8)) {
            throw new cc("Protocol message had invalid UTF-8.");
        }
        cArr[i7] = (char) (((b7 & 31) << 6) | h(b8));
    }

    public static boolean e(byte b7) {
        return b7 >= 0;
    }

    public static boolean f(byte b7) {
        return b7 < -16;
    }

    public static boolean g(byte b7) {
        return b7 < -32;
    }

    private static int h(byte b7) {
        return b7 & 63;
    }

    private static boolean i(byte b7) {
        return b7 > -65;
    }
}
