package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.ya.ca;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f3630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3634g;

    public ai() {
        this(16, 0, 0, 0);
    }

    public final ak a() {
        int[] iArr;
        int i7 = this.f3628a;
        if (i7 == 1 && this.f3631d) {
            int[] iArr2 = new int[4];
            System.arraycopy(this.f3630c, 0, iArr2, 0, 2);
            System.arraycopy(this.f3630c, 0, iArr2, 2, 2);
            iArr = iArr2;
        } else {
            int i8 = i7 + i7;
            int[] iArr3 = new int[i8];
            System.arraycopy(this.f3630c, 0, iArr3, 0, i8);
            iArr = iArr3;
        }
        return new ak(iArr, this.f3632e, this.f3633f, this.f3634g, this.f3629b);
    }

    public final void b() {
        this.f3628a = 0;
    }

    public final boolean c(z zVar) {
        int i7 = zVar.f3783a;
        int i8 = zVar.f3784b;
        int i9 = this.f3628a;
        int i10 = i9 + i9;
        int[] iArr = this.f3630c;
        int length = iArr.length;
        if (i10 == length) {
            int[] iArr2 = new int[length + length];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f3630c = iArr2;
        }
        int i11 = this.f3628a;
        int i12 = i11 + i11;
        if (i11 > 0) {
            int[] iArr3 = this.f3630c;
            if (i7 == iArr3[i12 - 2] && i8 == iArr3[i12 - 1]) {
                this.f3631d = true;
                return false;
            }
        }
        int[] iArr4 = this.f3630c;
        iArr4[i12] = i7;
        iArr4[i12 + 1] = i8;
        this.f3628a = i11 + 1;
        return true;
    }

    public ai(int i7) {
        this(i7, 0, 0, 0);
    }

    public ai(int i7, int i8, int i9) {
        this(16, i7, i8, i9);
    }

    public ai(int i7, int i8, int i9, int i10) {
        this.f3631d = false;
        this.f3629b = 0.0f;
        ca.a(i7 > 0);
        this.f3630c = new int[i7 + i7];
        this.f3628a = 0;
        this.f3632e = i8;
        this.f3633f = i9;
        this.f3634g = i10;
    }
}
