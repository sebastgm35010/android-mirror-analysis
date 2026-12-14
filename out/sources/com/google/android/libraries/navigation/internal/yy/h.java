package com.google.android.libraries.navigation.internal.yy;

import com.mapbox.search.result.SearchAddress;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    static void a(boolean z6, double d7, RoundingMode roundingMode) {
        if (z6) {
            return;
        }
        throw new ArithmeticException("rounded value is out of range for input " + d7 + " and rounding mode " + String.valueOf(roundingMode));
    }

    public static void b(boolean z6, String str, long j7, long j8) {
        if (z6) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j7 + SearchAddress.SEPARATOR + j8 + ")");
    }

    public static void c(boolean z6) {
        if (!z6) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
