package org.joda.time.chrono;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
final class k extends g6.l {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final c f59550h0;

    k(c cVar, org.joda.time.g gVar) {
        super(org.joda.time.d.G(), gVar);
        this.f59550h0 = cVar;
    }

    @Override // g6.b
    protected int A(String str, Locale locale) {
        return m.h(locale).c(str);
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59550h0.f0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public String c(int i7, Locale locale) {
        return m.h(locale).d(i7);
    }

    @Override // g6.b, org.joda.time.c
    public String e(int i7, Locale locale) {
        return m.h(locale).e(i7);
    }

    @Override // g6.b, org.joda.time.c
    public int i(Locale locale) {
        return m.h(locale).i();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return 7;
    }

    @Override // g6.l, org.joda.time.c
    public int k() {
        return 1;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f59550h0.H();
    }
}
