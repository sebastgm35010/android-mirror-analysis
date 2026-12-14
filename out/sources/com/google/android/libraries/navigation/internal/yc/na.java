package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
abstract class na implements my {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof my) {
            my myVar = (my) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(b(), myVar.b()) && com.google.android.libraries.navigation.internal.ya.am.a(a(), myVar.a()) && com.google.android.libraries.navigation.internal.ya.am.a(c(), myVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a(), c()});
    }

    public final String toString() {
        return "(" + String.valueOf(b()) + "," + String.valueOf(a()) + ")=" + String.valueOf(c());
    }
}
