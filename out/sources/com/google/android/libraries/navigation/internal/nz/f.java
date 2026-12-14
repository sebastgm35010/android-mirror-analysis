package com.google.android.libraries.navigation.internal.nz;

import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static f c(float f7, float f8) {
        return new c(d(f7), d(f8));
    }

    private static float d(float f7) {
        if (Float.isNaN(f7)) {
            return 0.0f;
        }
        return MathUtils.clamp(f7, -1.0f, 1.0f);
    }

    public abstract float a();

    public abstract float b();
}
