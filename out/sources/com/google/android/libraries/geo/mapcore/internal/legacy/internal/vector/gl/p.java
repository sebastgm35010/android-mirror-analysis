package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import android.graphics.Color;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f3933a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map f3934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List f3936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f3937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f3940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f3941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f3942j;

    public p(float f7, int i7) {
        this(f7, i7, false);
    }

    public final int c(bn bnVar, bn bnVar2) {
        Integer num = (Integer) this.f3934b.get(bnVar);
        if (num == null) {
            int i7 = this.f3937e;
            this.f3937e = i7 + 1;
            Integer numValueOf = Integer.valueOf(i7);
            g(i7, bnVar, bnVar2);
            num = numValueOf;
        }
        return num.intValue();
    }

    public final int d(ai aiVar) {
        return this.f3940h.b(aiVar);
    }

    public final int e() {
        int size = this.f3937e;
        if (size == 0) {
            size = this.f3935c.size();
        }
        return com.google.android.libraries.navigation.internal.hp.l.f(size * 5, 1);
    }

    public final bm f(ai aiVar, int i7) {
        return this.f3940h.c(aiVar, i7);
    }

    public final void g(int i7, bn bnVar, bn bnVar2) {
        this.f3934b.put(bnVar, Integer.valueOf(i7));
        while (i7 >= this.f3935c.size()) {
            this.f3935c.add(null);
            this.f3936d.add(null);
        }
        this.f3935c.set(i7, bnVar);
        this.f3936d.set(i7, bnVar2);
    }

    public final byte[] h() {
        float f7;
        int i7;
        int i8;
        int[] iArr;
        float f8;
        float f9;
        int iHSVToColor;
        float f10;
        p pVar = this;
        if (pVar.f3935c.isEmpty()) {
            return null;
        }
        int iE = e();
        int size = iE - (pVar.f3935c.size() * 5);
        byte[] bArr = new byte[iE * 128];
        int i9 = 4;
        k kVar = new k(pVar, bArr, 4, size);
        l lVar = new l(pVar);
        int i10 = 0;
        while (i10 < pVar.f3935c.size()) {
            bn bnVar = (bn) pVar.f3935c.get(i10);
            ai aiVarF = bnVar.f(pVar.f3938f);
            int iB = pVar.f3940h.b(aiVarF);
            int i11 = 0;
            while (true) {
                f7 = 1.0f;
                if (i11 >= i9) {
                    break;
                }
                if (i11 < iB) {
                    int i12 = 0;
                    for (int i13 : pVar.f3940h.c(aiVarF, i11).f32544e) {
                        i12 += i13;
                    }
                    if (i12 != 0) {
                        float f11 = i12;
                        f7 = 1.0f / (f11 + f11);
                    }
                }
                int i14 = 0;
                for (int i15 = 0; i15 < i9; i15++) {
                    float f12 = f7 * 255.0f;
                    int iMin = Math.min(255, (int) f12);
                    i14 = (i14 << 8) | iMin;
                    f7 = f12 - iMin;
                }
                kVar.a(i14);
                kVar.f3929g = 0;
                kVar.f3928f.clear();
                i11++;
            }
            int iMax = Math.max(0, pVar.f3938f);
            int iC = bnVar.c(iMax) + iMax;
            int i16 = 0;
            while (i16 < i9) {
                int i17 = iMax + i16;
                if (i17 >= iC) {
                    i17 = iC - 1;
                }
                ai aiVarF2 = bnVar.f(Math.max(0, i17));
                int iB2 = pVar.f3940h.b(aiVarF2);
                int i18 = 0;
                while (i18 < i9) {
                    if (i18 >= iB2) {
                        int i19 = i17 + 1;
                        while (true) {
                            if (i19 >= i9) {
                                iHSVToColor = 0;
                                break;
                            }
                            ai aiVarF3 = bnVar.f(Math.max(0, i19 >= iC ? iC - 1 : i19));
                            if (i18 < pVar.f3940h.b(aiVarF3)) {
                                iHSVToColor = pVar.f3940h.c(aiVarF3, i18).f32541b;
                                break;
                            }
                            i19++;
                            i9 = 4;
                        }
                    } else {
                        iHSVToColor = pVar.f3940h.c(aiVarF2, i18).f32541b;
                    }
                    if (pVar.f3941i.contains(bnVar)) {
                        Color.colorToHSV(iHSVToColor, pVar.f3942j);
                        float[] fArr = pVar.f3942j;
                        f10 = 1.0f;
                        fArr[2] = Math.min(1.0f, fArr[2] * 1.5f);
                        iHSVToColor = Color.HSVToColor(fArr);
                    } else {
                        f10 = 1.0f;
                    }
                    int i20 = (iHSVToColor >>> 24) | (iHSVToColor << 8);
                    kVar.f3928f.c(i20);
                    kVar.a(i20);
                    i18++;
                    f7 = f10;
                    iC = iC;
                    i9 = 4;
                }
                int i21 = iC;
                int[] iArr2 = lVar.f3932b;
                char c7 = 0;
                iArr2[0] = 0;
                char c8 = 1;
                iArr2[1] = 0;
                int i22 = 0;
                int i23 = 4;
                while (i22 < i23) {
                    int[] iArr3 = lVar.f3932b;
                    iArr3[c7] = iArr3[c7] << 8;
                    iArr3[c8] = iArr3[c8] << 8;
                    int iMin2 = i22 < iB2 ? (int) Math.min(65535.0d, Math.floor((lVar.f3931a.f3940h.c(aiVarF2, i22).f32543d / 255.0f) * 65535.0f)) : 0;
                    int[] iArr4 = lVar.f3932b;
                    iArr4[0] = iArr4[0] | (iMin2 / 256);
                    iArr4[1] = (iMin2 % 256) | iArr4[1];
                    i22++;
                    i10 = i10;
                    c8 = 1;
                    i23 = 4;
                    c7 = 0;
                }
                int i24 = i10;
                int[] iArr5 = lVar.f3932b;
                for (int i25 = 0; i25 < 2; i25++) {
                    kVar.a(iArr5[i25]);
                }
                i16++;
                i10 = i24;
                iC = i21;
                i9 = 4;
                f7 = 1.0f;
            }
            int i26 = i10;
            int i27 = i9;
            for (int i28 = 0; i28 < i27; i28++) {
                kVar.a(0);
            }
            ai aiVarF4 = bnVar.f(iMax);
            int iB3 = pVar.f3940h.b(aiVarF4);
            int i29 = 0;
            while (i29 < i27) {
                int[] iArr6 = i29 < iB3 ? pVar.f3940h.c(aiVarF4, i29).f32544e : f3933a;
                byte[] bArr2 = new byte[32];
                if (iArr6.length == 0) {
                    Arrays.fill(bArr2, 0, 32, (byte) -1);
                } else {
                    int i30 = 0;
                    for (int i31 : iArr6) {
                        i30 += i31;
                    }
                    float f13 = kVar.f3930h.f3939g;
                    int i32 = 0;
                    int i33 = 32;
                    while (i32 < i33) {
                        ar.b(true, "Invalid texel index");
                        int length = iArr6.length;
                        if ((length & 1) == 1) {
                            length += length;
                            i7 = i30 + i30;
                        } else {
                            i7 = i30;
                        }
                        float f14 = i32;
                        l lVar2 = lVar;
                        ai aiVar = aiVarF4;
                        int i34 = 0;
                        int i35 = 0;
                        boolean z6 = true;
                        while (true) {
                            if (i34 >= length) {
                                throw new IllegalStateException("Couldn't find dash");
                            }
                            i8 = iB3;
                            float f15 = i7 * f14;
                            int i36 = i7;
                            int i37 = iArr6[i34 % iArr6.length] + i35;
                            iArr = iArr6;
                            f8 = i37;
                            f9 = f15 / 32.0f;
                            if (f9 <= f8) {
                                break;
                            }
                            z6 = !z6;
                            i34++;
                            i35 = i37;
                            iB3 = i8;
                            i7 = i36;
                            iArr6 = iArr;
                        }
                        float f16 = 8.0f / f13;
                        float f17 = f9 - i35;
                        float f18 = f8 - f9;
                        bArr2[i32] = (byte) Math.round(((f17 <= f16 || f18 <= f16) ? 0.5f + ((Math.min(f17, f18) / f16) * (true != z6 ? -0.5f : 0.5f)) : z6 ? 1.0f : 0.0f) * 255.0f);
                        i32++;
                        i33 = 32;
                        lVar = lVar2;
                        aiVarF4 = aiVar;
                        iB3 = i8;
                        iArr6 = iArr;
                    }
                }
                l lVar3 = lVar;
                ai aiVar2 = aiVarF4;
                int i38 = iB3;
                int iN = kVar.f3928f.n(kVar.f3929g);
                int i39 = 0;
                for (int i40 = 32; i39 < i40; i40 = 32) {
                    kVar.a(((bArr2[i39] & 255) * (iN & 255)) / 255);
                    i39++;
                }
                kVar.f3929g++;
                i29++;
                i27 = 4;
                pVar = this;
                lVar = lVar3;
                aiVarF4 = aiVar2;
                iB3 = i38;
            }
            i10 = i26 + 1;
            i9 = 4;
            pVar = this;
        }
        for (int i41 = 0; i41 < kVar.f3927e; i41++) {
            for (int i42 = 0; i42 < 32; i42++) {
                kVar.a(0);
            }
        }
        kVar.f3924b = 0;
        return bArr;
    }

    public p(float f7, int i7, boolean z6) {
        this.f3934b = new HashMap();
        this.f3935c = new ArrayList();
        this.f3936d = new ArrayList();
        this.f3937e = 0;
        this.f3941i = new HashSet();
        this.f3942j = new float[3];
        this.f3939g = f7;
        this.f3938f = i7;
        this.f3940h = z6 ? new j() : new m();
    }
}
