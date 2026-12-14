package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26994a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f26996c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f26995b = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f26997d = new float[100];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f26998e = null;

    public u(float f7) {
        this.f26996c = f7;
    }

    private final float c(float f7, int i7, float f8) {
        ar.b(i7 < 100, "bucket must be smaller than numBuckets!");
        int i8 = i7 - 1;
        while (i8 >= 0 && this.f26998e[i8] == 0) {
            i8--;
        }
        if (i8 < 0) {
            i8 = i7;
        }
        return ((((i8 + 0.5f) + (((i7 - i8) * (f8 - f7)) / this.f26998e[i7])) * (this.f26996c + 0.0f)) / 100.0f) + 0.0f;
    }

    public final com.google.android.libraries.navigation.internal.yu.ae a() {
        float f7;
        float f8;
        float f9;
        com.google.android.libraries.navigation.internal.yu.ad adVar = (com.google.android.libraries.navigation.internal.yu.ad) com.google.android.libraries.navigation.internal.yu.ae.f40955a.q();
        int i7 = this.f26994a;
        if (!adVar.f15117b.G()) {
            adVar.x();
        }
        com.google.android.libraries.navigation.internal.yu.ae aeVar = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
        aeVar.f40957b |= 1;
        aeVar.f40958c = i7;
        int i8 = this.f26994a;
        if (i8 == 0) {
            return (com.google.android.libraries.navigation.internal.yu.ae) adVar.v();
        }
        float[] fArr = this.f26997d;
        int i9 = 0;
        if (fArr != null) {
            Arrays.sort(fArr, 0, i8);
            float f10 = this.f26997d[((int) Math.ceil(((double) this.f26994a) * 0.5d)) - 1];
            if (!adVar.f15117b.G()) {
                adVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.ae aeVar2 = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
            aeVar2.f40957b |= 2;
            aeVar2.f40959d = f10;
            float f11 = this.f26997d[((int) Math.ceil(((double) this.f26994a) * 0.75d)) - 1];
            if (!adVar.f15117b.G()) {
                adVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.ae aeVar3 = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
            aeVar3.f40957b |= 4;
            aeVar3.f40960e = f11;
            float f12 = this.f26997d[((int) Math.ceil(((double) this.f26994a) * 0.9d)) - 1];
            if (!adVar.f15117b.G()) {
                adVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.ae aeVar4 = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
            aeVar4.f40957b |= 8;
            aeVar4.f40961f = f12;
        } else {
            float f13 = i8;
            float f14 = 0.0f;
            while (true) {
                f7 = 0.5f * f13;
                if (i9 >= 100) {
                    break;
                }
                float f15 = this.f26998e[i9] + f14;
                if (f15 >= f7) {
                    break;
                }
                i9++;
                f14 = f15;
            }
            float fC = c(f14, i9, f7);
            if (!adVar.f15117b.G()) {
                adVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.ae aeVar5 = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
            aeVar5.f40957b |= 2;
            aeVar5.f40959d = fC;
            float f16 = this.f26994a;
            while (true) {
                f8 = 0.75f * f16;
                if (i9 >= 100) {
                    break;
                }
                float f17 = this.f26998e[i9] + f14;
                if (f17 >= f8) {
                    break;
                }
                i9++;
                f14 = f17;
            }
            float fC2 = c(f14, i9, f8);
            if (!adVar.f15117b.G()) {
                adVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.ae aeVar6 = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
            aeVar6.f40957b |= 4;
            aeVar6.f40960e = fC2;
            float f18 = this.f26994a;
            while (true) {
                f9 = 0.9f * f18;
                if (i9 >= 100) {
                    break;
                }
                float f19 = this.f26998e[i9] + f14;
                if (f19 >= f9) {
                    break;
                }
                i9++;
                f14 = f19;
            }
            float fC3 = c(f14, i9, f9);
            if (!adVar.f15117b.G()) {
                adVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.ae aeVar7 = (com.google.android.libraries.navigation.internal.yu.ae) adVar.f15117b;
            aeVar7.f40957b |= 8;
            aeVar7.f40961f = fC3;
        }
        return (com.google.android.libraries.navigation.internal.yu.ae) adVar.v();
    }

    public final void b(float f7) {
        if (this.f26998e == null && this.f26994a == 100) {
            this.f26998e = new int[100];
            this.f26994a = 0;
            for (int i7 = 0; i7 < 100; i7++) {
                b(this.f26997d[i7]);
            }
            this.f26997d = null;
        }
        int[] iArr = this.f26998e;
        if (iArr == null) {
            this.f26997d[this.f26994a] = f7;
        } else {
            int iMax = Math.max(0, Math.min(99, Math.round(((f7 + 0.0f) * 100.0f) / (this.f26996c + 0.0f))));
            iArr[iMax] = iArr[iMax] + 1;
        }
        this.f26994a++;
    }

    public final String toString() {
        ak akVarB = new ak("QuantilesTracker").e("logScale", false).b("minValue", 0.0f).b("maxValue", this.f26996c);
        akVarB.g("values", Arrays.toString(this.f26997d));
        akVarB.g("counts", Arrays.toString(this.f26998e));
        return akVarB.toString();
    }
}
