package com.google.android.libraries.navigation.internal.yo;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f40553a = "0123456789abcdef".toCharArray();

    public abstract int a();

    public abstract int b();

    public abstract long c();

    public abstract boolean d(l lVar);

    public abstract byte[] e();

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (b() == lVar.b() && d(lVar)) {
                return true;
            }
        }
        return false;
    }

    public byte[] f() {
        return e();
    }

    public final int hashCode() {
        if (b() >= 32) {
            return a();
        }
        byte[] bArrF = f();
        int i7 = bArrF[0] & 255;
        for (int i8 = 1; i8 < bArrF.length; i8++) {
            i7 |= (bArrF[i8] & 255) << (i8 * 8);
        }
        return i7;
    }

    public final String toString() {
        byte[] bArrF = f();
        int length = bArrF.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b7 : bArrF) {
            char[] cArr = f40553a;
            sb.append(cArr[(b7 >> 4) & 15]);
            sb.append(cArr[b7 & 15]);
        }
        return sb.toString();
    }
}
