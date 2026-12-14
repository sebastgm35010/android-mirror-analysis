package org.joda.time.chrono;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
final class l extends g6.b {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final c f59551f0;

    l(c cVar) {
        super(org.joda.time.d.I());
        this.f59551f0 = cVar;
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59551f0.B0(j7) <= 0 ? 0 : 1;
    }

    @Override // g6.b, org.joda.time.c
    public String e(int i7, Locale locale) {
        return m.h(locale).g(i7);
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g g() {
        return g6.q.n(org.joda.time.h.h());
    }

    @Override // g6.b, org.joda.time.c
    public int i(Locale locale) {
        return m.h(locale).j();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return 1;
    }

    @Override // org.joda.time.c
    public int k() {
        return 0;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return null;
    }

    @Override // org.joda.time.c
    public boolean p() {
        return false;
    }

    @Override // g6.b, org.joda.time.c
    public long s(long j7) {
        if (b(j7) == 0) {
            return this.f59551f0.I0(0L, 1);
        }
        return Long.MAX_VALUE;
    }

    @Override // g6.b, org.joda.time.c
    public long t(long j7) {
        if (b(j7) == 1) {
            return this.f59551f0.I0(0L, 1);
        }
        return Long.MIN_VALUE;
    }

    @Override // g6.b, org.joda.time.c
    public long u(long j7) {
        return t(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long v(long j7) {
        return t(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long w(long j7) {
        return t(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g6.g.h(this, i7, 0, 1);
        if (b(j7) == i7) {
            return j7;
        }
        return this.f59551f0.I0(j7, -this.f59551f0.B0(j7));
    }

    @Override // g6.b, org.joda.time.c
    public long y(long j7, String str, Locale locale) {
        return x(j7, m.h(locale).f(str));
    }
}
