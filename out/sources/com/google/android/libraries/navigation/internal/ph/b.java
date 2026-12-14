package com.google.android.libraries.navigation.internal.ph;

import android.graphics.Color;
import android.graphics.Typeface;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bv;
import com.google.android.libraries.navigation.internal.ps.o;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static float a(ai aiVar) {
        bv bvVar = aiVar.f32390r;
        float f7 = bvVar != null ? ((o) bvVar).f32759d : 2.8f;
        if (Color.alpha(c(aiVar)) == 0) {
            return 0.0f;
        }
        return f7;
    }

    public static float b(int i7, d dVar, float f7) {
        return Math.max(dVar.f31895c, Math.min(32.0f, i7 * dVar.f31897e)) * f7;
    }

    public static int c(ai aiVar) {
        if (aiVar.q()) {
            return ((o) aiVar.f32390r).f32757b;
        }
        int iD = d(aiVar);
        return (((((((iD >>> 16) & 255) * 77) + (((iD >>> 8) & 255) * 151)) + ((iD & 255) * 28)) >> 8) >= 192 ? 8421504 : ViewCompat.MEASURED_SIZE_MASK) | ((((iD >>> 24) * 160) / 255) << 24);
    }

    public static int d(ai aiVar) {
        int i7 = aiVar.q() ? ((o) aiVar.f32390r).f32756a : -9541545;
        if (i7 == 0) {
            return -9541545;
        }
        return i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static Typeface e(int i7, boolean z6) {
        ?? r6;
        Typeface typefaceCreate = null;
        if (i7 > 0) {
            boolean zK = bv.k(i7);
            r6 = zK;
            if (bv.l(i7)) {
                r6 = (zK ? 1 : 0) | 2;
            }
            if (bv.m(i7)) {
                typefaceCreate = Typeface.create(true != z6 ? "sans-serif-light" : "google-sans-light", r6 == true ? 1 : 0);
            } else if (bv.n(i7)) {
                try {
                    typefaceCreate = Typeface.create(z6 ? "google-sans-medium" : "sans-serif-medium", r6 == true ? 1 : 0);
                } catch (Exception unused) {
                }
            }
        } else {
            r6 = 0;
        }
        if (typefaceCreate == null && z6) {
            typefaceCreate = Typeface.create("google-sans", (int) r6);
        }
        return typefaceCreate == null ? Typeface.defaultFromStyle(r6) : typefaceCreate;
    }
}
