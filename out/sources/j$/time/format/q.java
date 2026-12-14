package j$.time.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f48255f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f48256g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f48257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f48258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f48259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f48260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48261e;

    static {
        HashMap map = new HashMap();
        map.put('G', j$.time.temporal.a.ERA);
        map.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        map.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.p pVar = j$.time.temporal.i.f48325a;
        map.put('Q', pVar);
        map.put('q', pVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        map.put('M', aVar);
        map.put('L', aVar);
        map.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        map.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        map.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        map.put('E', aVar2);
        map.put('c', aVar2);
        map.put('e', aVar2);
        map.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        map.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        map.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        map.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        map.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        map.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        map.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        map.put('S', aVar3);
        map.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        map.put('n', aVar3);
        map.put('N', j$.time.temporal.a.NANO_OF_DAY);
        map.put('g', j$.time.temporal.k.f48334a);
    }

    public q() {
        this.f48257a = this;
        this.f48259c = new ArrayList();
        this.f48261e = -1;
        this.f48258b = null;
        this.f48260d = false;
    }

    private q(q qVar) {
        this.f48257a = this;
        this.f48259c = new ArrayList();
        this.f48261e = -1;
        this.f48258b = qVar;
        this.f48260d = true;
    }

    private int d(h hVar) {
        Objects.requireNonNull(hVar, "pp");
        q qVar = this.f48257a;
        qVar.getClass();
        qVar.f48259c.add(hVar);
        q qVar2 = this.f48257a;
        qVar2.f48261e = -1;
        return qVar2.f48259c.size() - 1;
    }

    private void j(k kVar) {
        k kVarB;
        q qVar = this.f48257a;
        int i7 = qVar.f48261e;
        if (i7 < 0) {
            qVar.f48261e = d(kVar);
            return;
        }
        k kVar2 = (k) qVar.f48259c.get(i7);
        int i8 = kVar.f48239b;
        int i9 = kVar.f48240c;
        if (i8 == i9 && kVar.f48241d == x.NOT_NEGATIVE) {
            kVarB = kVar2.c(i9);
            d(kVar.b());
            this.f48257a.f48261e = i7;
        } else {
            kVarB = kVar2.b();
            this.f48257a.f48261e = d(kVar);
        }
        this.f48257a.f48259c.set(i7, kVarB);
    }

    private b u(Locale locale, w wVar, j$.time.chrono.t tVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f48257a.f48258b != null) {
            n();
        }
        g gVar = new g(this.f48259c, false);
        v vVar = v.f48272a;
        return new b(gVar, locale, wVar, tVar);
    }

    public final void a(b bVar) {
        d(bVar.f());
    }

    public final void b(j$.time.temporal.a aVar) {
        d(new i(aVar));
    }

    public final void c() {
        d(new j());
    }

    public final void e(char c7) {
        d(new f(c7));
    }

    public final void f(String str) {
        if (str.isEmpty()) {
            return;
        }
        d(str.length() == 1 ? new f(str.charAt(0)) : new n(str));
    }

    public final void g(String str, String str2) {
        d(new l(str, str2));
    }

    public final void h() {
        d(l.f48244e);
    }

    public final void i(j$.time.temporal.a aVar, HashMap map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        y yVar = y.FULL;
        d(new o(aVar, yVar, new c(new t(Collections.singletonMap(yVar, linkedHashMap)))));
    }

    public final void k(j$.time.temporal.p pVar, int i7) {
        Objects.requireNonNull(pVar, "field");
        if (i7 >= 1 && i7 <= 19) {
            j(new k(pVar, i7, i7, x.NOT_NEGATIVE));
        } else {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i7);
        }
    }

    public final void l(j$.time.temporal.p pVar, int i7, int i8, x xVar) {
        if (i7 == i8 && xVar == x.NOT_NEGATIVE) {
            k(pVar, i8);
            return;
        }
        Objects.requireNonNull(pVar, "field");
        Objects.requireNonNull(xVar, "signStyle");
        if (i7 < 1 || i7 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i7);
        }
        if (i8 < 1 || i8 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i8);
        }
        if (i8 >= i7) {
            j(new k(pVar, i7, i8, xVar));
            return;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i8 + " < " + i7);
    }

    public final void m() {
        d(new p(f48255f));
    }

    public final void n() {
        q qVar = this.f48257a;
        if (qVar.f48258b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (qVar.f48259c.size() <= 0) {
            this.f48257a = this.f48257a.f48258b;
            return;
        }
        q qVar2 = this.f48257a;
        g gVar = new g(qVar2.f48259c, qVar2.f48260d);
        this.f48257a = this.f48257a.f48258b;
        d(gVar);
    }

    public final void o() {
        q qVar = this.f48257a;
        qVar.f48261e = -1;
        this.f48257a = new q(qVar);
    }

    public final void p() {
        d(m.INSENSITIVE);
    }

    public final void q() {
        d(m.SENSITIVE);
    }

    public final void r() {
        d(m.LENIENT);
    }

    public final void s() {
        d(m.STRICT);
    }

    final b t(w wVar, j$.time.chrono.t tVar) {
        return u(Locale.getDefault(), wVar, tVar);
    }

    public final void v() {
        u(Locale.getDefault(), w.SMART, null);
    }
}
