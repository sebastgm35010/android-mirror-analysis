package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f40531a = new aa(0, true);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40532b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f40533c = true;

    public aa(int i7, boolean z6) {
    }

    public static int f(byte[] bArr, int i7) {
        return com.google.android.libraries.navigation.internal.za.i.b(bArr[i7 + 3], bArr[i7 + 2], bArr[i7 + 1], bArr[i7]);
    }

    public static int g(int i7, int i8) {
        return (Integer.rotateLeft(i7 ^ i8, 13) * 5) - 430675100;
    }

    public static int h(int i7) {
        return Integer.rotateLeft(i7 * (-862048943), 15) * 461845907;
    }

    public static long i(char c7) {
        int i7 = ((c7 >>> 6) & 63) | 128;
        return ((long) (c7 >>> '\f')) | 224 | ((long) (i7 << 8)) | ((long) (((c7 & '?') | 128) << 16));
    }

    public static long j(char c7) {
        return ((long) (c7 >>> 6)) | 192 | ((long) (((c7 & '?') | 128) << 8));
    }

    public static long k(int i7) {
        return ((((long) (i7 & 63)) | 128) << 24) | ((((long) ((i7 >>> 12) & 63)) | 128) << 8) | ((long) (i7 >>> 18)) | 240 | ((((long) ((i7 >>> 6) & 63)) | 128) << 16);
    }

    public static l l(int i7, int i8) {
        int i9 = i7 ^ i8;
        int i10 = (i9 ^ (i9 >>> 16)) * (-2048144789);
        int i11 = (i10 ^ (i10 >>> 13)) * (-1028477387);
        return new j(i11 ^ (i11 >>> 16));
    }

    @Override // com.google.android.libraries.navigation.internal.yo.b
    public final l d(byte[] bArr, int i7) {
        int iA = 0;
        ar.j(0, i7, bArr.length);
        int i8 = 0;
        int iG = 0;
        while (true) {
            int i9 = i8 + 4;
            if (i9 > i7) {
                break;
            }
            iG = g(iG, h(f(bArr, i8)));
            i8 = i9;
        }
        int i10 = 0;
        while (i8 < i7) {
            iA ^= com.google.android.libraries.navigation.internal.za.m.a(bArr[i8]) << i10;
            i8++;
            i10 += 8;
        }
        return l(h(iA) ^ iG, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.m
    public final n e() {
        return new z(0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aa)) {
            return false;
        }
        int i7 = ((aa) obj).f40532b;
        return true;
    }

    public final int hashCode() {
        return aa.class.hashCode();
    }

    public final String toString() {
        return "Hashing.murmur3_32(0)";
    }
}
