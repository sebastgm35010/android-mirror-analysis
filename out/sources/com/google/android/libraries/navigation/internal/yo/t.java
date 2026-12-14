package com.google.android.libraries.navigation.internal.yo;

import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q f40562a;

    static {
        q qVar = p.INSTANCE;
        try {
            if ("amd64".equals(System.getProperty("os.arch"))) {
                qVar = ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? s.UNSAFE_LITTLE_ENDIAN : s.UNSAFE_BIG_ENDIAN;
            }
        } catch (Throwable unused) {
        }
        f40562a = qVar;
    }

    static int a(byte[] bArr, int i7) {
        int i8 = bArr[i7] & 255;
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i9 << 8) | i8 | (i10 << 16);
    }

    static long b(byte[] bArr, int i7) {
        return f40562a.a(bArr, i7);
    }
}
