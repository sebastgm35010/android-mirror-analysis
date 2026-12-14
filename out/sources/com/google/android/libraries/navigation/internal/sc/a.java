package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.aef.eh;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bd f35121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f35122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f35123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public hx f35124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public hv f35125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public er f35126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public er f35127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Double f35128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.n f35129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in f35130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acr.s f35131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f35132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public EnumMap f35133m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f35134n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Long f35135o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public eh f35136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f35137q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f35138r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f35139s;

    @Override // com.google.android.libraries.navigation.internal.sc.aa
    public final ab a() {
        if (this.f35139s == 3) {
            return new b(this.f35121a, this.f35122b, this.f35123c, this.f35137q, this.f35124d, this.f35125e, this.f35126f, this.f35127g, this.f35128h, this.f35129i, this.f35130j, null, this.f35138r, this.f35132l, this.f35133m, this.f35134n, this.f35135o, this.f35136p);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f35139s & 1) == 0) {
            sb.append(" restrictToIndashIncidents");
        }
        if ((this.f35139s & 2) == 0) {
            sb.append(" allowOffroadRouting");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.sc.aa
    public final void b(boolean z6) {
        this.f35138r = z6;
        this.f35139s = (byte) (this.f35139s | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.sc.aa
    public final void c(boolean z6) {
        this.f35137q = z6;
        this.f35139s = (byte) (this.f35139s | 1);
    }
}
