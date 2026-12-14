package com.google.android.libraries.navigation.internal.mq;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static boolean a(TypedValue typedValue) {
        int i7 = typedValue.type;
        return i7 >= 28 && i7 <= 31;
    }

    public static TypedValue b(@AttrRes int i7, Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return typedValue;
        }
        throw new IllegalArgumentException(String.format("Failed to resolve theme attribute: %s (resolveRefs = %s)", g.a(i7, context), Boolean.TRUE));
    }
}
