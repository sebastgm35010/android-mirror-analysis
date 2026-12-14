package com.google.android.libraries.navigation.internal.bh;

import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.z;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final e c(ak akVar, int i7, double d7) {
        if (akVar.e() < 2 || i7 < 0 || i7 >= akVar.e()) {
            return null;
        }
        if (i7 == akVar.e() - 1) {
            i7--;
            d7 += (double) akVar.c(i7);
        }
        while (i7 > 0 && d7 < 0.0d) {
            i7--;
            d7 += (double) akVar.c(i7);
        }
        while (i7 < akVar.e() - 2 && d7 >= akVar.c(i7)) {
            d7 -= (double) akVar.c(i7);
            i7++;
        }
        return new e(i7, d7, akVar);
    }

    @JvmStatic
    @JvmOverloads
    public final e a(ak polyline, int i7, double d7) {
        Intrinsics.j(polyline, "polyline");
        return c(polyline, i7, 0.0d);
    }

    @JvmStatic
    @JvmOverloads
    public final e b(ak polyline, int i7, double d7) {
        Intrinsics.j(polyline, "polyline");
        if (polyline.e() >= 2 && i7 < polyline.e()) {
            return c(polyline, i7, d7 * (i7 < polyline.e() + (-1) ? z.g((z) polyline.p().get(i7), (z) polyline.p().get(i7 + 1)) : z.g((z) polyline.p().get(i7), (z) polyline.p().get(i7 - 1))));
        }
        return null;
    }
}
