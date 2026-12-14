package com.google.android.libraries.navigation.internal.dd;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.abb.ku;
import com.google.android.libraries.navigation.internal.abb.kv;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.hi.t;
import com.google.android.libraries.navigation.internal.hi.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f22436a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f22439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f22440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22442f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f22444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f22445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hc.p f22446j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f22438l = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.dd.h");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final t f22437b = new t("savedLocationShiftCoefficients", y.f25880b);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22447k = ku.f9263b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f22443g = new long[6];

    public h(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.hc.p pVar, Executor executor) {
        this.f22444h = dVar;
        this.f22446j = pVar;
        this.f22445i = executor;
        c(dVar);
    }

    public static synchronized void b(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.hc.p pVar, Executor executor) {
        f22436a = new h(dVar, pVar, executor);
    }

    private final synchronized void c(com.google.android.libraries.navigation.internal.hi.d dVar) {
        kv kvVar = (kv) dVar.f(f22437b, (dg) kv.f9265a.H(7), null);
        if (kvVar != null) {
            a(kvVar);
            return;
        }
        long[] jArr = this.f22443g;
        jArr[0] = 0;
        jArr[1] = 1000000;
        jArr[2] = 0;
        jArr[3] = 0;
        jArr[4] = 0;
        jArr[5] = 1000000;
        this.f22441e = 0;
        this.f22442f = 0;
        this.f22447k = ku.f9263b;
    }

    public final void a(kv kvVar) {
        int iA = ku.a(kvVar.f9268c);
        if (iA == 0) {
            iA = ku.f9262a;
        }
        this.f22447k = iA;
        for (int i7 = 0; i7 < 6; i7++) {
            this.f22443g[i7] = kvVar.f9269d.a(i7);
        }
        this.f22442f = kvVar.f9271f;
        this.f22441e = kvVar.f9272g;
        com.google.android.libraries.navigation.internal.aeg.z zVar = kvVar.f9270e;
        int i8 = (zVar == null ? com.google.android.libraries.navigation.internal.aeg.z.f18100a : zVar).f18103c;
        if (zVar == null) {
            zVar = com.google.android.libraries.navigation.internal.aeg.z.f18100a;
        }
        this.f22439c = z.w(i8, zVar.f18104d);
    }
}
