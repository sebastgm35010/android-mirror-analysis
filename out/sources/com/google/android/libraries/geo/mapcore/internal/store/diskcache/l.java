package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aeg.ai;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.libraries.navigation.internal.qe.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f4262a = TimeUnit.DAYS.toMillis(45);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f4264c;

    public l(g gVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f4263b = gVar;
        this.f4264c = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.b
    public final void a(ai aiVar) {
        if (aiVar != null) {
            com.google.android.libraries.navigation.internal.dv.j jVar = (com.google.android.libraries.navigation.internal.dv.j) com.google.android.libraries.navigation.internal.dv.k.f23188a.q();
            com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
            int i7 = com.google.android.libraries.navigation.internal.dv.m.f23196a;
            if (!hVar.f15117b.G()) {
                hVar.x();
            }
            bi biVar = hVar.f15117b;
            com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar;
            if (i7 == 0) {
                throw null;
            }
            iVar.f23186c = i7;
            iVar.f23185b |= 1;
            String str = aiVar.f17707c;
            if (!biVar.G()) {
                hVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
            str.getClass();
            iVar2.f23185b |= 2;
            iVar2.f23187d = str;
            if (!jVar.f15117b.G()) {
                jVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.k kVar = (com.google.android.libraries.navigation.internal.dv.k) jVar.f15117b;
            com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
            iVar3.getClass();
            kVar.f23191c = iVar3;
            kVar.f23190b |= 1;
            long epochMilli = this.f4264c.g().toEpochMilli() + f4262a;
            if (!jVar.f15117b.G()) {
                jVar.x();
            }
            bi biVar2 = jVar.f15117b;
            com.google.android.libraries.navigation.internal.dv.k kVar2 = (com.google.android.libraries.navigation.internal.dv.k) biVar2;
            kVar2.f23190b |= 8;
            kVar2.f23193e = epochMilli;
            if (!biVar2.G()) {
                jVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.k kVar3 = (com.google.android.libraries.navigation.internal.dv.k) jVar.f15117b;
            kVar3.f23190b |= 2;
            kVar3.f23192d = "";
            try {
                this.f4263b.i((com.google.android.libraries.navigation.internal.dv.k) jVar.v(), aiVar.m());
            } catch (IOException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1186)).p("Failed to insert resource:");
            }
        }
    }
}
