package com.google.android.libraries.navigation.internal.bv;

import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.acr.s;
import com.google.android.libraries.navigation.internal.ado.h;
import com.google.android.libraries.navigation.internal.aef.av;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aba.b f21307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f21308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bm.a f21309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21310g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f21312i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hv f21304a = hv.f17144a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f21313j = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21305b = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap f21314k = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.h f21306c = com.google.android.libraries.navigation.internal.acv.h.f14831a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final av f21315l = av.f16403a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Long f21316m = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21311h = false;

    public final b a() {
        hv hvVar = this.f21304a;
        if (hvVar.f17148d != 64) {
            jy jyVar = hvVar.f17150f;
            if (((jyVar == null ? jy.f14297a : jyVar).f14299b & 1) == 0) {
                throw new UnsupportedOperationException("Travel mode must be set");
            }
            if (jyVar == null) {
                jyVar = jy.f14297a;
            }
            if ((jyVar.f14299b & 2) == 0) {
                throw new UnsupportedOperationException("Travel mode Filtering must be set");
            }
        }
        return new b(this.f21304a, er.o(this.f21313j), er.o(this.f21305b), this.f21315l, this.f21306c, this.f21307d, this.f21308e, this.f21309f, this.f21310g, null, this.f21311h, false, null, this.f21314k);
    }

    public final void b(cg cgVar) {
        this.f21313j.add(cgVar);
    }
}
