package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class cb implements ag {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.qi.k f30485b = new com.google.android.libraries.navigation.internal.qi.k(new Object());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f30486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qh.h f30487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.ph.d f30488e = com.google.android.libraries.navigation.internal.ph.d.f31893a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pk.g f30489f;

    public cb(Executor executor, com.google.android.libraries.navigation.internal.qh.h hVar, com.google.android.libraries.navigation.internal.pk.g gVar) {
        this.f30486c = executor;
        this.f30487d = hVar;
        this.f30489f = gVar;
    }

    private static void c(com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.ace.dt dtVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, List list) {
        for (int i7 = 0; i7 < dtVar.f11818c.size(); i7++) {
            com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(i7);
            com.google.android.libraries.navigation.internal.ps.ai aiVarA = gVar.a(dpVar, ejVar, ejVar.X());
            if (aiVarA.i() && !aiVarA.f32392t.c()) {
                list.add(new ca(dpVar.f11803c, aiVarA.f32392t, aiVarA));
            }
        }
        com.google.android.libraries.navigation.internal.ps.ai aiVarC = gVar.c(dtVar, ejVar, ejVar.X());
        if (!aiVarC.i() || aiVarC.f32392t.c()) {
            return;
        }
        list.add(new ca("", aiVarC.f32392t, aiVarC));
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ag
    public final com.google.android.libraries.navigation.internal.ze.bh a(com.google.android.libraries.navigation.internal.pf.ej ejVar) {
        final ArrayList arrayList = new ArrayList(3);
        com.google.android.libraries.navigation.internal.pf.b bVar = (com.google.android.libraries.navigation.internal.pf.b) ejVar;
        com.google.android.libraries.navigation.internal.ace.dt dtVar = bVar.f31448a.f11869c;
        if (dtVar == null) {
            dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        com.google.android.libraries.navigation.internal.pk.g gVar = this.f30489f;
        c(gVar, dtVar, ejVar, arrayList);
        com.google.android.libraries.navigation.internal.ace.dt dtVar2 = bVar.f31448a.f11870d;
        if (dtVar2 == null) {
            dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        c(gVar, dtVar2, ejVar, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        final com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
        this.f30486c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.by
            @Override // java.lang.Runnable
            public final void run() {
                cb cbVar = this.f30475a;
                com.google.android.libraries.navigation.internal.ph.d dVar = cbVar.f30488e;
                Executor executor = cbVar.f30486c;
                com.google.android.libraries.navigation.internal.ze.by byVar2 = byVar;
                List<ca> list = arrayList;
                bz bzVar = new bz(executor, byVar2, list.size());
                int i7 = 0;
                for (ca caVar : list) {
                    if (com.google.android.libraries.navigation.internal.ph.a.a(caVar.f30482a, caVar.f30483b, caVar.f30484c, dVar, cbVar.f30487d, "prefetch", bzVar) != null) {
                        i7++;
                    }
                }
                for (int i8 = 0; i8 < i7; i8++) {
                    bzVar.a(cb.f30485b);
                }
            }
        });
        return byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ag
    public final void b(com.google.android.libraries.navigation.internal.ph.d dVar) {
        this.f30488e = dVar;
    }
}
