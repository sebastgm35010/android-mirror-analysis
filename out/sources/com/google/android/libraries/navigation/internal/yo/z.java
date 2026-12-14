package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
final class z extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f40579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40580c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40578a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40581d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40582e = false;

    public z(int i7) {
    }

    private final void e(int i7, long j7) {
        long j8 = this.f40579b;
        int i8 = this.f40580c;
        long j9 = ((j7 & 4294967295L) << i8) | j8;
        this.f40579b = j9;
        int i9 = i8 + (i7 * 8);
        this.f40580c = i9;
        this.f40581d += i7;
        if (i9 >= 32) {
            this.f40578a = aa.g(this.f40578a, aa.h((int) j9));
            this.f40579b = j9 >>> 32;
            this.f40580c = i9 - 32;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final void c(byte b7) {
        e(1, b7 & 255);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final n d(byte[] bArr, int i7) {
        int i8 = 0;
        ar.j(0, i7, bArr.length);
        while (true) {
            int i9 = i8 + 4;
            if (i9 > i7) {
                break;
            }
            e(4, aa.f(bArr, i8));
            i8 = i9;
        }
        while (i8 < i7) {
            c(bArr[i8]);
            i8++;
        }
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final n f(CharSequence charSequence, Charset charset) {
        if (!StandardCharsets.UTF_8.equals(charset)) {
            return super.f(charSequence, charset);
        }
        int length = charSequence.length();
        int i7 = 0;
        while (true) {
            int i8 = i7 + 4;
            if (i8 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i7);
            char cCharAt2 = charSequence.charAt(i7 + 1);
            char cCharAt3 = charSequence.charAt(i7 + 2);
            char cCharAt4 = charSequence.charAt(i7 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            e(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
            i7 = i8;
        }
        while (i7 < length) {
            char cCharAt5 = charSequence.charAt(i7);
            if (cCharAt5 < 128) {
                e(1, cCharAt5);
            } else if (cCharAt5 < 2048) {
                e(2, aa.j(cCharAt5));
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                e(3, aa.i(cCharAt5));
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i7);
                if (iCodePointAt == cCharAt5) {
                    a(charSequence.subSequence(i7, length).toString().getBytes(charset));
                    return this;
                }
                e(4, aa.k(iCodePointAt));
                i7++;
            }
            i7++;
        }
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final void g(int i7) {
        e(4, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final l n() {
        ar.k(!this.f40582e);
        this.f40582e = true;
        int iH = this.f40578a ^ aa.h((int) this.f40579b);
        this.f40578a = iH;
        return aa.l(iH, this.f40581d);
    }
}
