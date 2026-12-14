package com.google.android.libraries.navigation.internal.oj;

import android.util.DisplayMetrics;
import com.google.android.libraries.navigation.internal.ow.gb;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f29953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f29954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f29955c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DisplayMetrics f29956d;

    public m(DisplayMetrics displayMetrics, float f7) {
        this.f29953a = 65.0f;
        this.f29956d = displayMetrics;
        this.f29953a = f7;
    }

    public static float b(float f7) {
        if (Float.isNaN(f7) || Float.isInfinite(f7)) {
            return 0.0f;
        }
        return (f7 % 360.0f) + (f7 < 0.0f ? 360 : 0);
    }

    public static float c(float f7) {
        if (Float.isNaN(f7)) {
            return 2.0f;
        }
        return Math.max(2.0f, Math.min(f7, 21.0f));
    }

    public final float a(float f7) {
        if (f7 >= 13.5f) {
            return this.f29953a;
        }
        if (f7 > 11.75f) {
            return (((f7 - 11.75f) * (this.f29953a - 45.0f)) / 1.75f) + 45.0f;
        }
        if (f7 > 10.0f) {
            return (((f7 - 10.0f) * 15.0f) / 1.75f) + 30.0f;
        }
        return 30.0f;
    }

    public final float d(float f7, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        l lVar = this.f29954b;
        float fMax = 2.0f;
        float fMin = 21.0f;
        if (lVar != null) {
            fMin = Math.min(21.0f, ((gb) lVar).f30781b.a(zVar));
            gb gbVar = (gb) this.f29954b;
            t tVar = gbVar.f30780a;
            fMax = Math.max(2.0f, gbVar.f30781b.b());
        }
        float fMax2 = Math.max(fMax, Math.min(f7, fMin));
        return Float.isNaN(fMax2) ? fMax : fMax2;
    }

    public final com.google.android.libraries.navigation.internal.ol.d e(com.google.android.libraries.navigation.internal.ol.d dVar) {
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a(dVar);
        f(aVar);
        return aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    public final void f(com.google.android.libraries.navigation.internal.ol.a aVar) {
        int iN;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = aVar.f30040b;
        ar.q(zVar);
        float fD = d(aVar.f30041c, zVar);
        aVar.f30041c = fD;
        DisplayMetrics displayMetrics = this.f29956d;
        if (displayMetrics != null) {
            float f7 = displayMetrics.heightPixels / displayMetrics.density;
            zVar.f3783a = com.google.android.libraries.geo.mapcore.api.model.z.s(zVar.f3783a);
            int iCeil = (int) Math.ceil(f7 * 0.5f * com.google.android.libraries.geo.mapcore.api.model.w.a(fD));
            int i7 = zVar.f3784b;
            int i8 = 536870912 - iCeil;
            if (i8 < 0) {
                i8 = 0;
            }
            if (i7 > i8) {
                zVar.f3784b = i8;
            } else {
                iN = -i8;
                if (i7 < iN) {
                }
            }
            aVar.e(zVar);
            float fMax = Math.max(0.0f, Math.min(aVar.f30042d, a(fD)));
            aVar.f30042d = true != Float.isNaN(fMax) ? fMax : 0.0f;
            aVar.f30043e = b(aVar.f30043e);
            aVar.f30044f = com.google.android.libraries.navigation.internal.ol.e.e(aVar.f30044f);
        }
        zVar.f3783a = com.google.android.libraries.geo.mapcore.api.model.z.s(zVar.f3783a);
        iN = com.google.android.libraries.geo.mapcore.api.model.z.n(zVar.f3784b);
        zVar.f3784b = iN;
        aVar.e(zVar);
        float fMax2 = Math.max(0.0f, Math.min(aVar.f30042d, a(fD)));
        aVar.f30042d = true != Float.isNaN(fMax2) ? fMax2 : 0.0f;
        aVar.f30043e = b(aVar.f30043e);
        aVar.f30044f = com.google.android.libraries.navigation.internal.ol.e.e(aVar.f30044f);
    }
}
