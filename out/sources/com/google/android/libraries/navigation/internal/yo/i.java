package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class i extends l implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f40550a;

    public i(byte[] bArr) {
        ar.q(bArr);
        this.f40550a = bArr;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final int a() {
        int length = this.f40550a.length;
        ar.m(length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", length);
        byte[] bArr = this.f40550a;
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final int b() {
        return this.f40550a.length * 8;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final long c() {
        int length = this.f40550a.length;
        int i7 = 1;
        ar.m(length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", length);
        long j7 = this.f40550a[0] & 255;
        while (true) {
            byte[] bArr = this.f40550a;
            if (i7 >= Math.min(bArr.length, 8)) {
                return j7;
            }
            j7 |= (((long) bArr[i7]) & 255) << (i7 * 8);
            i7++;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final boolean d(l lVar) {
        if (this.f40550a.length != lVar.f().length) {
            return false;
        }
        boolean z6 = true;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f40550a;
            if (i7 >= bArr.length) {
                return z6;
            }
            z6 &= bArr[i7] == lVar.f()[i7];
            i7++;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final byte[] e() {
        return (byte[]) this.f40550a.clone();
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final byte[] f() {
        return this.f40550a;
    }
}
