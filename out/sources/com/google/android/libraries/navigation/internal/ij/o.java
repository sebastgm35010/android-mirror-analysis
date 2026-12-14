package com.google.android.libraries.navigation.internal.ij;

import com.google.android.libraries.navigation.internal.abd.cw;
import com.google.android.libraries.navigation.internal.abd.cx;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.aef.em;
import com.google.android.libraries.navigation.internal.aef.en;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f26394a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ij.o");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f26395u = TimeUnit.HOURS.toMillis(6);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f26396v = TimeUnit.MINUTES.toMillis(1);
    private final Object A;
    private final v B;
    private int C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f26400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bl f26402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f26403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f26404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f26405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f26406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.fz.h f26407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Locale f26408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f26409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f26410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f26411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f26412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f26413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f26414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p f26415t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private m f26416w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f26417x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f26418y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f26419z;

    public o(b bVar, an anVar, bl blVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.aei.a aVar5, v vVar) {
        ArrayList arrayList = new ArrayList();
        this.f26404i = new Object();
        this.f26406k = new HashMap();
        this.f26415t = null;
        this.f26407l = com.google.android.libraries.navigation.internal.fz.h.f24612e;
        this.f26408m = null;
        this.f26416w = null;
        this.f26409n = 0L;
        this.f26417x = "";
        this.f26418y = 0;
        this.f26410o = 0L;
        this.f26419z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f26411p = atomicBoolean;
        this.f26412q = 10000;
        this.A = new Object();
        this.C = 0;
        this.f26414s = 1;
        this.f26413r = arrayList;
        this.f26400e = bVar;
        this.f26401f = (com.google.android.libraries.navigation.internal.aei.a) anVar.f();
        this.f26402g = blVar;
        this.f26403h = bVar2;
        this.f26397b = aVar;
        this.f26398c = aVar2;
        this.f26405j = dVar;
        this.f26399d = aVar3;
        this.B = vVar;
        atomicBoolean.set(false);
        arrayList.add(new g(this, aVar4));
        arrayList.add(new i(this));
        arrayList.add(new k(this, aVar5));
    }

    public final long a(long j7, com.google.android.libraries.navigation.internal.mb.b bVar) {
        if (j7 <= 0) {
            return 0L;
        }
        long jB = b();
        return Math.min(jB, Math.max(0L, jB - (bVar.g().toEpochMilli() - j7)));
    }

    final long b() {
        return Math.max(f26396v, Math.min(f26395u, TimeUnit.MINUTES.toMillis(com.google.android.libraries.navigation.internal.gk.b.a(this.f26405j).f10372l)));
    }

    public final void c(long j7, f fVar) {
        d(j7, fVar, null);
    }

    public final void d(long j7, f fVar, String str) {
        synchronized (this.f26404i) {
            try {
                String str2 = fVar.f26374l;
                this.f26403h.g().toEpochMilli();
                m mVar = this.f26416w;
                if (mVar != null) {
                    if (am.a(mVar.f26386a, this.f26407l) && this.f26416w.f26387b.equals(this.f26408m) && this.f26416w.f26390e) {
                        return;
                    } else {
                        this.f26416w.a();
                    }
                }
                m mVar2 = new m(this, this.f26407l, this.f26408m, fVar, str, j7 == 0);
                this.f26416w = mVar2;
                com.google.android.libraries.navigation.internal.io.n.a(this.f26402g.schedule(mVar2, j7, TimeUnit.MILLISECONDS), this.f26402g);
                if (j7 == 0 && fVar.equals(f.SERVER_RESET_SIGNAL)) {
                    ((com.google.android.libraries.navigation.internal.kc.a) this.f26397b.a()).d(com.google.android.libraries.navigation.internal.kd.am.f27421p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(m mVar, com.google.android.libraries.navigation.internal.aef.y yVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        synchronized (this.f26404i) {
            try {
                if (mVar.f26391f) {
                    return;
                }
                boolean z6 = true;
                ar.a(mVar == this.f26416w);
                this.f26416w = null;
                long jMax = 0;
                if (yVar == null) {
                    long jA = a(this.f26409n, this.f26403h);
                    if (jA <= 0) {
                        if (am.a(oVar, com.google.android.libraries.navigation.internal.gs.o.f25214b) || am.a(oVar, com.google.android.libraries.navigation.internal.gs.o.f25223k)) {
                            jA = 10000;
                        } else {
                            int i7 = this.f26412q;
                            this.f26412q = Math.min(1800000, (int) (i7 * 1.1f));
                            jA = i7;
                        }
                    }
                    c(jA, f.RETRY);
                    return;
                }
                long epochMilli = this.f26403h.g().toEpochMilli();
                long jConvert = TimeUnit.MINUTES.convert(epochMilli - this.f26409n, TimeUnit.MILLISECONDS);
                if (this.f26409n != 0) {
                    jMax = Math.max(1L, jConvert);
                }
                ((com.google.android.libraries.navigation.internal.kc.a) this.f26397b.a()).f(com.google.android.libraries.navigation.internal.kd.am.f27406a, jMax);
                this.f26409n = epochMilli;
                String str = mVar.f26388c.f26374l;
                this.f26417x = str;
                String str2 = mVar.f26389d;
                if (str2 != null) {
                    this.f26417x = str + " from " + str2 + " thread";
                }
                if ((yVar.f17679b & 4) != 0) {
                    this.f26410o = yVar.f17682e;
                }
                c(b(), f.REFRESH);
                this.f26412q = 10000;
                for (en enVar : yVar.f17680c) {
                    em emVarB = em.b(enVar.f16804e);
                    if (emVarB == null) {
                        emVarB = em.UNKNOWN_TYPE;
                    }
                    if (emVarB == em.PLATFORM) {
                        cx cxVar = enVar.X;
                        cw cwVar = (cxVar == null ? cx.f10144a : cxVar).f10146b;
                        if (cwVar == null) {
                            cwVar = cw.f10141a;
                        }
                        bq<Integer> bqVar = cwVar.f10143b;
                        if (cxVar == null) {
                            cxVar = cx.f10144a;
                        }
                        cw cwVar2 = cxVar.f10147c;
                        if (cwVar2 == null) {
                            cwVar2 = cw.f10141a;
                        }
                        bq<Integer> bqVar2 = cwVar2.f10143b;
                        if (!bqVar.isEmpty() || !bqVar2.isEmpty()) {
                            for (Integer num : bqVar) {
                                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) this.f26397b.a()).a(bqVar2.contains(num) ? com.google.android.libraries.navigation.internal.kd.am.M : com.google.android.libraries.navigation.internal.kd.am.K)).b(num.intValue());
                            }
                            for (Integer num2 : bqVar2) {
                                int iIntValue = num2.intValue();
                                if (!bqVar.contains(num2)) {
                                    ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) this.f26397b.a()).a(com.google.android.libraries.navigation.internal.kd.am.L)).b(iIntValue);
                                }
                            }
                            break;
                        }
                        break;
                    }
                }
                int i8 = this.f26418y + 1;
                this.f26418y = i8;
                p pVar = this.f26415t;
                synchronized (this.A) {
                    try {
                        if (i8 <= this.C) {
                            return;
                        }
                        this.C = i8;
                        if (mVar.f26387b == null) {
                            z6 = false;
                        }
                        ar.k(z6);
                        pVar.f26420a.e(yVar, false, mVar.f26386a, mVar.f26387b);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void finalize() {
        Iterator it = this.f26413r.iterator();
        while (it.hasNext()) {
            ((n) it.next()).c();
        }
    }
}
