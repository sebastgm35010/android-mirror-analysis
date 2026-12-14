package org.joda.time.chrono;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
final class n extends g {
    n(c cVar) {
        super(cVar, 2);
    }

    @Override // g6.b
    protected int A(String str, Locale locale) {
        return m.h(locale).p(str);
    }

    @Override // g6.b, org.joda.time.c
    public String c(int i7, Locale locale) {
        return m.h(locale).q(i7);
    }

    @Override // g6.b, org.joda.time.c
    public String e(int i7, Locale locale) {
        return m.h(locale).r(i7);
    }

    @Override // g6.b, org.joda.time.c
    public int i(Locale locale) {
        return m.h(locale).l();
    }
}
