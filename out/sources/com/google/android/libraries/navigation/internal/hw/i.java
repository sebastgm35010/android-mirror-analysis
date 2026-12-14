package com.google.android.libraries.navigation.internal.hw;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f26095a = new ThreadLocal();

    private static g e() {
        Locale locale = Locale.getDefault();
        ThreadLocal threadLocal = f26095a;
        g gVar = (g) threadLocal.get();
        if (gVar != null && gVar.f26084a.equals(locale)) {
            return gVar;
        }
        g gVar2 = new g(locale);
        threadLocal.set(gVar2);
        return gVar2;
    }

    public abstract double a();

    public abstract int b();

    public abstract h c();

    public final String d() {
        return (c() == h.MILES_P1 || c() == h.KILOMETERS_P1) ? e().f26085b.format(((double) b()) / 1000.0d) : e().f26086c.format(b() / 1000);
    }
}
