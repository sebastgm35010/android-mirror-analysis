package com.google.android.libraries.navigation.internal.lm;

import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class ag {
    public static String a(int i7) {
        if (i7 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i7 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i7 == 104) {
            return "LOW_POWER";
        }
        if (i7 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    public static void b(int i7) {
        boolean z6 = true;
        if (i7 != 100 && i7 != 102 && i7 != 104) {
            if (i7 == 105) {
                i7 = 105;
            } else {
                z6 = false;
            }
        }
        ba.c(z6, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i7));
    }
}
