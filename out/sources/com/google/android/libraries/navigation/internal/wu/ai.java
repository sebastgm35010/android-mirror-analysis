package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cs;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentMap f38983a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.xl.b f38984b = new com.google.android.libraries.navigation.internal.xl.b(e.f39082a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f38985c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.xi.p f38986d = null;

    static com.google.android.libraries.navigation.internal.ze.bh a(com.google.android.libraries.navigation.internal.wp.x xVar, final String str, String str2) {
        com.google.android.libraries.navigation.internal.xi.l lVarH = com.google.android.libraries.navigation.internal.xi.m.h();
        com.google.android.libraries.navigation.internal.xa.f fVar = new com.google.android.libraries.navigation.internal.xa.f(xVar.f38861d);
        fVar.b("phenotype");
        fVar.c("all_accounts.pb");
        lVarH.d(fVar.a());
        lVarH.c(e.f39082a);
        ((com.google.android.libraries.navigation.internal.xi.a) lVarH).f39185a = com.google.android.libraries.navigation.internal.ya.an.i(f38984b);
        lVarH.b();
        com.google.android.libraries.navigation.internal.xi.m mVarA = lVarH.a();
        com.google.android.libraries.navigation.internal.xi.p pVarA = f38986d;
        if (pVarA == null) {
            synchronized (f38985c) {
                try {
                    pVarA = f38986d;
                    if (pVarA == null) {
                        com.google.android.libraries.navigation.internal.xi.q qVar = new com.google.android.libraries.navigation.internal.xi.q();
                        qVar.f39273a = xVar.d();
                        qVar.f39274b = xVar.c();
                        qVar.b(com.google.android.libraries.navigation.internal.xi.ac.f39199a);
                        pVarA = qVar.a();
                        f38986d = pVarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        final String str3 = "";
        return pVarA.a(mVarA).b(new com.google.android.libraries.navigation.internal.ya.aa(str, str3) { // from class: com.google.android.libraries.navigation.internal.wu.ah

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f38981a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f38982b = "";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                e eVar = (e) obj;
                ConcurrentMap concurrentMap = ai.f38983a;
                b bVar = b.f39024a;
                cs csVar = eVar.f39084b;
                String str4 = this.f38981a;
                if (csVar.containsKey(str4)) {
                    bVar = (b) csVar.get(str4);
                }
                String str5 = this.f38982b;
                com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) bVar.H(5);
                bbVar.z(bVar);
                a aVar = (a) bbVar;
                if (!Collections.unmodifiableList(((b) aVar.f15117b).f39027c).contains(str5)) {
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    b bVar2 = (b) aVar.f15117b;
                    bz bzVar = bVar2.f39027c;
                    if (!bzVar.c()) {
                        bVar2.f39027c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                    }
                    bVar2.f39027c.add(str5);
                }
                com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) eVar.H(5);
                bbVar2.z(eVar);
                d dVar = (d) bbVar2;
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                b bVar3 = (b) aVar.f15117b;
                bVar3.f39026b |= 1;
                bVar3.f39028d = str5;
                b bVar4 = (b) aVar.v();
                bVar4.getClass();
                if (!dVar.f15117b.G()) {
                    dVar.x();
                }
                e eVar2 = (e) dVar.f15117b;
                cs csVar2 = eVar2.f39084b;
                if (!csVar2.f15185b) {
                    eVar2.f39084b = csVar2.a();
                }
                eVar2.f39084b.put(str4, bVar4);
                return (e) dVar.v();
            }
        }, xVar.d());
    }
}
