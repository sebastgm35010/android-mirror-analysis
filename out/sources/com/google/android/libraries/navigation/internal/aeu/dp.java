package com.google.android.libraries.navigation.internal.aeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
final class dp extends com.google.android.libraries.navigation.internal.aer.az {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.ar f18774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.r f18775f = com.google.android.libraries.navigation.internal.aer.r.IDLE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aer.aw f18776g;

    public dp(com.google.android.libraries.navigation.internal.aer.ar arVar) {
        this.f18774e = arVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final com.google.android.libraries.navigation.internal.aer.cl a(com.google.android.libraries.navigation.internal.aer.av avVar) {
        Boolean bool;
        List list = avVar.f18352a;
        if (list.isEmpty()) {
            List list2 = avVar.f18352a;
            com.google.android.libraries.navigation.internal.aer.c cVar = avVar.f18353b;
            com.google.android.libraries.navigation.internal.aer.cl clVarB = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("NameResolver returned no usable address. addrs=" + String.valueOf(list2) + ", attrs=" + String.valueOf(cVar));
            b(clVarB);
            return clVarB;
        }
        Object obj = avVar.f18354c;
        if ((obj instanceof dm) && (bool = ((dm) obj).f18768a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, new Random());
            list = arrayList;
        }
        com.google.android.libraries.navigation.internal.aer.aw awVar = this.f18776g;
        if (awVar == null) {
            com.google.android.libraries.navigation.internal.aer.ar arVar = this.f18774e;
            com.google.android.libraries.navigation.internal.aer.am amVar = new com.google.android.libraries.navigation.internal.aer.am();
            amVar.b(list);
            com.google.android.libraries.navigation.internal.aer.aw awVarB = arVar.b(amVar.a());
            awVarB.d(new dl(this, awVarB));
            this.f18776g = awVarB;
            f(com.google.android.libraries.navigation.internal.aer.r.CONNECTING, new dn(com.google.android.libraries.navigation.internal.aer.as.b(awVarB)));
            awVarB.b();
        } else {
            awVar.e(list);
        }
        return com.google.android.libraries.navigation.internal.aer.cl.f18429b;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void b(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        com.google.android.libraries.navigation.internal.aer.aw awVar = this.f18776g;
        if (awVar != null) {
            awVar.c();
            this.f18776g = null;
        }
        f(com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE, new dn(com.google.android.libraries.navigation.internal.aer.as.a(clVar)));
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void d() {
        com.google.android.libraries.navigation.internal.aer.aw awVar = this.f18776g;
        if (awVar != null) {
            awVar.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void e() {
        com.google.android.libraries.navigation.internal.aer.aw awVar = this.f18776g;
        if (awVar != null) {
            awVar.c();
        }
    }

    public final void f(com.google.android.libraries.navigation.internal.aer.r rVar, com.google.android.libraries.navigation.internal.aer.ax axVar) {
        this.f18775f = rVar;
        this.f18774e.f(rVar, axVar);
    }
}
