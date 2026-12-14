package com.google.android.libraries.navigation.internal.aaf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ScheduledExecutorService f6585a = com.google.android.libraries.navigation.internal.aad.ah.e("mapTier");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ec f6588d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public du f6590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final gx f6591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f6592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final gi f6593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f6594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final be f6595k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final hw f6597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final dz f6598n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile ScheduledFuture f6586b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6587c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public en f6589e = en.TIER_UNSPECIFIED;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6599o = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Executor f6596l = com.google.android.libraries.navigation.internal.aad.ah.a();

    public eo(String str, gx gxVar, gi giVar, m mVar, be beVar, ec ecVar, hw hwVar, dz dzVar) {
        this.f6592h = str;
        this.f6591g = gxVar;
        this.f6593i = giVar;
        this.f6594j = mVar;
        this.f6595k = beVar;
        this.f6588d = ecVar;
        this.f6597m = hwVar;
        this.f6598n = dzVar;
        h();
    }

    private final com.google.android.libraries.navigation.internal.aeg.d e() {
        return this.f6589e == en.TIER_BASIC ? com.google.android.libraries.navigation.internal.aeg.d.BASE_MAP_CREATE_DYNAMIC : com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD;
    }

    private final void f(com.google.android.libraries.navigation.internal.aeg.d dVar) {
        int iOrdinal = dVar.ordinal();
        gi giVar = this.f6593i;
        if (iOrdinal != 5) {
            if (giVar.f6801b.contains(dVar)) {
                return;
            }
        } else if (giVar.f6801b.contains(com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD) || giVar.f6801b.contains(com.google.android.libraries.navigation.internal.aeg.d.BASE_MAP_CREATE_DYNAMIC)) {
            return;
        }
        this.f6593i.b(dVar, this.f6592h, this.f6598n);
    }

    private final void g(com.google.android.libraries.navigation.internal.aeg.d dVar) {
        du duVar = this.f6590f;
        if (duVar != null) {
            duVar.f(this);
        }
        du duVarA = dy.a(this.f6594j, this.f6595k, dVar, this.f6597m);
        this.f6590f = duVarA;
        duVarA.f6529a.add(this);
    }

    private final boolean h() {
        gx gxVar = this.f6591g;
        HashMap map = gxVar.f6837e;
        String str = this.f6592h;
        en enVar = map.containsKey(str) ? (en) gxVar.f6837e.get(str) : en.TIER_UNSPECIFIED;
        if (enVar.equals(this.f6589e) && enVar.equals(en.TIER_UNSPECIFIED)) {
            enVar = com.google.android.libraries.navigation.internal.ya.aq.c(this.f6592h) ? en.TIER_BASIC : en.TIER_PREMIUM;
        }
        if (enVar == this.f6589e || enVar == en.TIER_UNSPECIFIED) {
            return false;
        }
        this.f6589e = enVar;
        return true;
    }

    public final void a() {
        if (this.f6586b != null) {
            this.f6586b.cancel(false);
            this.f6586b = null;
        }
    }

    final void b(final String str) {
        a();
        this.f6596l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.el
            @Override // java.lang.Runnable
            public final void run() {
                this.f6579a.f6588d.m(str);
            }
        });
    }

    public final void c(int i7) {
        this.f6597m.c(com.google.android.libraries.navigation.internal.aav.b.MAP_TIER_CHANGED);
        com.google.android.libraries.navigation.internal.aeg.d dVarE = e();
        g(dVarE);
        f(dVarE);
        ArrayList arrayList = this.f6587c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((em) arrayList.get(i8)).i(this.f6589e, i7);
        }
        if (com.google.android.libraries.navigation.internal.aeo.ab.f18213a.a().a()) {
            if (this.f6589e == en.TIER_PREMIUM) {
                this.f6588d.k();
            } else {
                this.f6588d.l();
            }
        }
    }

    final void d() {
        a();
        if (h()) {
            c(1);
        } else if (this.f6599o) {
            this.f6599o = false;
            com.google.android.libraries.navigation.internal.aeg.d dVarE = e();
            g(dVarE);
            f(dVarE);
        }
    }
}
