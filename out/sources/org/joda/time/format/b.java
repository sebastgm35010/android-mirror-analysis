package org.joda.time.format;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeZone;
import org.joda.time.p;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f59609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f59610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f59611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f59612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final org.joda.time.a f59613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DateTimeZone f59614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f59615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f59616h;

    b(m mVar, k kVar) {
        this.f59609a = mVar;
        this.f59610b = kVar;
        this.f59611c = null;
        this.f59612d = false;
        this.f59613e = null;
        this.f59614f = null;
        this.f59615g = null;
        this.f59616h = 2000;
    }

    private void f(Appendable appendable, long j7, org.joda.time.a aVar) {
        m mVarI = i();
        org.joda.time.a aVarJ = j(aVar);
        DateTimeZone dateTimeZoneP = aVarJ.p();
        int offset = dateTimeZoneP.getOffset(j7);
        long j8 = offset;
        long j9 = j7 + j8;
        if ((j7 ^ j9) < 0 && (j8 ^ j7) >= 0) {
            dateTimeZoneP = DateTimeZone.UTC;
            offset = 0;
            j9 = j7;
        }
        mVarI.i(appendable, j9, aVarJ.L(), offset, dateTimeZoneP, this.f59611c);
    }

    private k h() {
        k kVar = this.f59610b;
        if (kVar != null) {
            return kVar;
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    private m i() {
        m mVar = this.f59609a;
        if (mVar != null) {
            return mVar;
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    private org.joda.time.a j(org.joda.time.a aVar) {
        org.joda.time.a aVarC = org.joda.time.e.c(aVar);
        org.joda.time.a aVar2 = this.f59613e;
        if (aVar2 != null) {
            aVarC = aVar2;
        }
        DateTimeZone dateTimeZone = this.f59614f;
        return dateTimeZone != null ? aVarC.M(dateTimeZone) : aVarC;
    }

    public d a() {
        return l.b(this.f59610b);
    }

    k b() {
        return this.f59610b;
    }

    m c() {
        return this.f59609a;
    }

    public long d(String str) {
        return new e(0L, j(this.f59613e), this.f59611c, this.f59615g, this.f59616h).l(h(), str);
    }

    public String e(p pVar) {
        StringBuilder sb = new StringBuilder(i().g());
        try {
            g(sb, pVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public void g(Appendable appendable, p pVar) {
        f(appendable, org.joda.time.e.g(pVar), org.joda.time.e.f(pVar));
    }

    public b k(org.joda.time.a aVar) {
        return this.f59613e == aVar ? this : new b(this.f59609a, this.f59610b, this.f59611c, this.f59612d, aVar, this.f59614f, this.f59615g, this.f59616h);
    }

    public b l(DateTimeZone dateTimeZone) {
        return this.f59614f == dateTimeZone ? this : new b(this.f59609a, this.f59610b, this.f59611c, false, this.f59613e, dateTimeZone, this.f59615g, this.f59616h);
    }

    public b m() {
        return l(DateTimeZone.UTC);
    }

    private b(m mVar, k kVar, Locale locale, boolean z6, org.joda.time.a aVar, DateTimeZone dateTimeZone, Integer num, int i7) {
        this.f59609a = mVar;
        this.f59610b = kVar;
        this.f59611c = locale;
        this.f59612d = z6;
        this.f59613e = aVar;
        this.f59614f = dateTimeZone;
        this.f59615g = num;
        this.f59616h = i7;
    }
}
