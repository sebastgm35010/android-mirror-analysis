package j$.time.format;

import com.mapbox.search.result.SearchAddress;
import j$.time.A;
import j$.time.C0884c;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f48225f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f48226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Locale f48227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f48228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j$.time.chrono.m f48229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A f48230e;

    static {
        q qVar = new q();
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        x xVar = x.EXCEEDS_PAD;
        qVar.l(aVar, 4, 10, xVar);
        qVar.e('-');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        qVar.k(aVar2, 2);
        qVar.e('-');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        qVar.k(aVar3, 2);
        w wVar = w.STRICT;
        j$.time.chrono.t tVar = j$.time.chrono.t.f48208d;
        b bVarT = qVar.t(wVar, tVar);
        q qVar2 = new q();
        qVar2.p();
        qVar2.a(bVarT);
        qVar2.h();
        qVar2.t(wVar, tVar);
        q qVar3 = new q();
        qVar3.p();
        qVar3.a(bVarT);
        qVar3.o();
        qVar3.h();
        qVar3.t(wVar, tVar);
        q qVar4 = new q();
        j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
        qVar4.k(aVar4, 2);
        qVar4.e(':');
        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
        qVar4.k(aVar5, 2);
        qVar4.o();
        qVar4.e(':');
        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
        qVar4.k(aVar6, 2);
        qVar4.o();
        qVar4.b(j$.time.temporal.a.NANO_OF_SECOND);
        b bVarT2 = qVar4.t(wVar, null);
        q qVar5 = new q();
        qVar5.p();
        qVar5.a(bVarT2);
        qVar5.h();
        qVar5.t(wVar, null);
        q qVar6 = new q();
        qVar6.p();
        qVar6.a(bVarT2);
        qVar6.o();
        qVar6.h();
        qVar6.t(wVar, null);
        q qVar7 = new q();
        qVar7.p();
        qVar7.a(bVarT);
        qVar7.e('T');
        qVar7.a(bVarT2);
        b bVarT3 = qVar7.t(wVar, tVar);
        q qVar8 = new q();
        qVar8.p();
        qVar8.a(bVarT3);
        qVar8.r();
        qVar8.h();
        qVar8.s();
        b bVarT4 = qVar8.t(wVar, tVar);
        q qVar9 = new q();
        qVar9.a(bVarT4);
        qVar9.o();
        qVar9.e('[');
        qVar9.q();
        qVar9.m();
        qVar9.e(']');
        qVar9.t(wVar, tVar);
        q qVar10 = new q();
        qVar10.a(bVarT3);
        qVar10.o();
        qVar10.h();
        qVar10.o();
        qVar10.e('[');
        qVar10.q();
        qVar10.m();
        qVar10.e(']');
        qVar10.t(wVar, tVar);
        q qVar11 = new q();
        qVar11.p();
        qVar11.l(aVar, 4, 10, xVar);
        qVar11.e('-');
        qVar11.k(j$.time.temporal.a.DAY_OF_YEAR, 3);
        qVar11.o();
        qVar11.h();
        qVar11.t(wVar, tVar);
        q qVar12 = new q();
        qVar12.p();
        qVar12.l(j$.time.temporal.i.f48327c, 4, 10, xVar);
        qVar12.f("-W");
        qVar12.k(j$.time.temporal.i.f48326b, 2);
        qVar12.e('-');
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_WEEK;
        qVar12.k(aVar7, 1);
        qVar12.o();
        qVar12.h();
        qVar12.t(wVar, tVar);
        q qVar13 = new q();
        qVar13.p();
        qVar13.c();
        f48225f = qVar13.t(wVar, null);
        q qVar14 = new q();
        qVar14.p();
        qVar14.k(aVar, 4);
        qVar14.k(aVar2, 2);
        qVar14.k(aVar3, 2);
        qVar14.o();
        qVar14.r();
        qVar14.g("+HHMMss", "Z");
        qVar14.s();
        qVar14.t(wVar, tVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        q qVar15 = new q();
        qVar15.p();
        qVar15.r();
        qVar15.o();
        qVar15.i(aVar7, map);
        qVar15.f(SearchAddress.SEPARATOR);
        qVar15.n();
        qVar15.l(aVar3, 1, 2, x.NOT_NEGATIVE);
        qVar15.e(' ');
        qVar15.i(aVar2, map2);
        qVar15.e(' ');
        qVar15.k(aVar, 4);
        qVar15.e(' ');
        qVar15.k(aVar4, 2);
        qVar15.e(':');
        qVar15.k(aVar5, 2);
        qVar15.o();
        qVar15.e(':');
        qVar15.k(aVar6, 2);
        qVar15.n();
        qVar15.e(' ');
        qVar15.g("+HHMM", "GMT");
        qVar15.t(w.SMART, tVar);
    }

    b(g gVar, Locale locale, w wVar, j$.time.chrono.t tVar) {
        v vVar = v.f48272a;
        this.f48226a = gVar;
        Objects.requireNonNull(locale, "locale");
        this.f48227b = locale;
        this.f48228c = vVar;
        Objects.requireNonNull(wVar, "resolverStyle");
        this.f48229d = tVar;
        this.f48230e = null;
    }

    public final String a(j$.time.temporal.m mVar) {
        StringBuilder sb = new StringBuilder(32);
        Objects.requireNonNull(mVar, "temporal");
        try {
            this.f48226a.n(new s(mVar, this), sb);
            return sb.toString();
        } catch (IOException e7) {
            throw new C0884c(e7.getMessage(), e7);
        }
    }

    public final j$.time.chrono.m b() {
        return this.f48229d;
    }

    public final v c() {
        return this.f48228c;
    }

    public final Locale d() {
        return this.f48227b;
    }

    public final A e() {
        return this.f48230e;
    }

    final g f() {
        return this.f48226a.a();
    }

    public final String toString() {
        String string = this.f48226a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
