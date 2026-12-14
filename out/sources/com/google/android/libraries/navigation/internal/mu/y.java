package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class y {
    public static x a(x xVar, float f7) {
        return b(xVar, new r(f7));
    }

    public static x b(final x xVar, final ar arVar) {
        return new x(new Object[]{xVar, arVar}) { // from class: com.google.android.libraries.navigation.internal.mu.y.1
            @ColorInt
            private final int d(Context context) {
                int iB = xVar.b(context);
                return (((int) (arVar.l(context) * (iB >>> 24))) << 24) | (iB & ViewCompat.MEASURED_SIZE_MASK);
            }

            @Override // com.google.android.libraries.navigation.internal.mu.x
            @ColorInt
            public final int b(Context context) {
                return d(context);
            }

            @Override // com.google.android.libraries.navigation.internal.mu.x
            public final ColorStateList c(Context context) {
                return ColorStateList.valueOf(d(context));
            }
        };
    }
}
