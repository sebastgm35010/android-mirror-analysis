package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class aq {
    public static by a() {
        return new by() { // from class: com.google.android.libraries.navigation.internal.mk.ao
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return Boolean.valueOf(aq.b(context));
            }
        };
    }

    public static boolean b(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static boolean c(Context context) {
        return !b(context);
    }
}
