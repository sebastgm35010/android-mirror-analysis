package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ya.an;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r implements Serializable {
    public static r e(com.google.android.libraries.navigation.internal.js.c cVar, int i7, an anVar) {
        return new c(cVar, new d(i7), anVar);
    }

    public abstract com.google.android.libraries.navigation.internal.js.c a();

    public abstract q b();

    public abstract an c();

    public final int d() {
        return ((d) b()).f26965a;
    }

    public final boolean f(String str) {
        return a().equals(com.google.android.libraries.navigation.internal.js.c.b(str).f());
    }

    public final boolean g() {
        return d() == 0;
    }
}
