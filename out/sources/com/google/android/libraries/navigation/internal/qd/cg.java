package com.google.android.libraries.navigation.internal.qd;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class cg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33520b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.cg");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f33521a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f33522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acg.an f33523d;

    public cg(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.acg.an anVar) {
        this.f33522c = bVar;
        this.f33523d = anVar;
    }

    final void a(com.google.android.libraries.navigation.internal.ps.bx bxVar) {
        if (this.f33521a.containsKey(bxVar)) {
            return;
        }
        this.f33521a.put(bxVar, new cf(this.f33522c, this.f33523d));
    }

    final void b(com.google.android.libraries.navigation.internal.ps.bx bxVar) {
        this.f33521a.remove(bxVar);
    }

    final boolean c(com.google.android.libraries.navigation.internal.ps.bx bxVar) {
        cf cfVar = (cf) this.f33521a.get(bxVar);
        if (cfVar == null) {
            return true;
        }
        if (cfVar.f33516a.g().toEpochMilli() < cfVar.f33519d) {
            cfVar.f33517b.name();
            cfVar.f33516a.g().toEpochMilli();
            return false;
        }
        cfVar.f33518c = Math.min(TimeUnit.DAYS.toMillis(1L), (long) (cfVar.f33518c * ((Math.random() * 0.9d) + 1.1d)));
        cfVar.f33519d = cfVar.f33516a.g().toEpochMilli() + cfVar.f33518c;
        cfVar.f33517b.name();
        return true;
    }
}
