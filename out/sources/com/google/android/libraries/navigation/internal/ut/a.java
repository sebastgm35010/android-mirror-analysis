package com.google.android.libraries.navigation.internal.ut;

import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.t;
import com.google.android.libraries.navigation.internal.yo.o;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static int a(long j7, String str) {
        if (aq.c(str)) {
            return 0;
        }
        return b(str + j7);
    }

    public static int b(String str) {
        if (aq.c(str)) {
            return 0;
        }
        return o.f40554a.b(str, t.f39545b).hashCode();
    }

    public static int c(long j7, String str) {
        if (aq.c(str)) {
            return 0;
        }
        return b(str + j7);
    }
}
