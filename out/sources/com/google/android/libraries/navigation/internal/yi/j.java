package com.google.android.libraries.navigation.internal.yi;

import com.google.android.libraries.navigation.internal.ye.am;
import com.google.android.libraries.navigation.internal.ye.t;
import com.google.android.libraries.navigation.internal.yg.ag;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f40431a = new j();

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ag
    public final t a(Class<?> cls, int i7) {
        StackTraceElement stackTraceElementA = com.google.android.libraries.navigation.internal.ym.a.a(cls, i7 + 1);
        return stackTraceElementA != null ? new am(stackTraceElementA) : t.f40299a;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ag
    public final String b(Class<? extends com.google.android.libraries.navigation.internal.ye.a<?>> cls) {
        StackTraceElement stackTraceElementA = com.google.android.libraries.navigation.internal.ym.a.a(cls, 1);
        if (stackTraceElementA != null) {
            return stackTraceElementA.getClassName();
        }
        throw new IllegalStateException("no caller found on the stack for: ".concat(cls.getName()));
    }

    public final String toString() {
        return "Default stack-based caller finder";
    }
}
