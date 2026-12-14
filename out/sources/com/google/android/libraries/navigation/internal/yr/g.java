package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g implements Serializable {
    public static int d(int i7) {
        ar.h(i7 > 0, "%s (%s) must be > 0", "numAttempts", i7);
        return Math.min(i7, 131072);
    }

    @Deprecated
    public abstract long a(int i7);

    public boolean b(int i7) {
        return a(i7) >= 0;
    }

    @Deprecated
    public long c(int i7, long j7) {
        if (b(i7)) {
            return a(i7);
        }
        return -1L;
    }
}
