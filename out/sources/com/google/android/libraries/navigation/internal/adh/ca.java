package com.google.android.libraries.navigation.internal.adh;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f15142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f15143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ByteBuffer f15144c;

    static {
        Charset.forName(C.ASCII_NAME);
        f15142a = Charset.forName("UTF-8");
        Charset.forName(C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f15143b = bArr;
        f15144c = ByteBuffer.wrap(bArr);
        ac.K(bArr);
    }

    public static int a(boolean z6) {
        return z6 ? 1231 : 1237;
    }

    public static int b(long j7) {
        return (int) (j7 ^ (j7 >>> 32));
    }

    static int c(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            i7 = (i7 * 31) + bArr[i10];
        }
        return i7;
    }

    static boolean d(cy cyVar) {
        if (!(cyVar instanceof d)) {
            return false;
        }
        throw null;
    }

    static void e(Object obj) {
        obj.getClass();
    }

    static void f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException("messageType");
        }
    }
}
