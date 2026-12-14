package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes4.dex */
public final class at implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32839a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f32840b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f32841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ar f32842d;

    public at(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, Executor executor) {
        n nVar = new n();
        this.f32841c = nVar;
        this.f32842d = new ar(aVar, executor, nVar, new br() { // from class: com.google.android.libraries.navigation.internal.pt.ap
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                ArrayList arrayList;
                at atVar = this.f32827a;
                synchronized (atVar.f32839a) {
                    arrayList = new ArrayList(atVar.f32840b.values());
                }
                arrayList.sort(Comparator.comparing(new Function() { // from class: com.google.android.libraries.navigation.internal.pt.am
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((d) ((as) obj).f32834a).f32870c;
                    }
                }).thenComparing(new Function() { // from class: com.google.android.libraries.navigation.internal.pt.an
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Integer.valueOf(((d) ((as) obj).f32834a).f32871d);
                    }
                }).thenComparingInt(new ToIntFunction() { // from class: com.google.android.libraries.navigation.internal.pt.ao
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return System.identityHashCode((as) obj);
                    }
                }));
                return er.o(arrayList);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.pt.al
    public final void a(com.google.android.libraries.navigation.internal.ny.f fVar) {
        synchronized (this.f32839a) {
            try {
                as asVar = (as) this.f32840b.remove(fVar);
                if (asVar != null) {
                    ((d) asVar.f32834a).f32868a.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pt.al
    public final void b(ak akVar) {
        com.google.android.libraries.navigation.internal.ny.e eVar = ((d) akVar).f32868a;
        synchronized (this.f32839a) {
            this.f32840b.putIfAbsent(eVar.a(), new as(akVar));
        }
        final ar arVar = this.f32842d;
        arVar.f32830b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pt.aq
            @Override // java.lang.Runnable
            public final void run() {
                ez ezVar;
                ar arVar2 = arVar;
                com.google.android.libraries.navigation.internal.aei.a aVar = arVar2.f32829a;
                Object objA = arVar2.f32832d.a();
                com.google.android.libraries.navigation.internal.oj.t tVar = new com.google.android.libraries.navigation.internal.oj.t((com.google.android.libraries.navigation.internal.oj.t) aVar.a());
                com.google.android.libraries.navigation.internal.qo.c cVar = new com.google.android.libraries.navigation.internal.qo.c(com.google.android.libraries.navigation.internal.ol.d.b(tVar.u()), tVar.q(), tVar.p(), tVar.l());
                synchronized (arVar2) {
                    ezVar = arVar2.f32833e;
                }
                ay ayVar = new ay(ezVar);
                arVar2.f32831c.a();
                p pVar = new p();
                nj njVarListIterator = ((eg) objA).listIterator();
                while (njVarListIterator.hasNext()) {
                    as asVar = (as) njVarListIterator.next();
                    d dVar = (d) asVar.f32834a;
                    nj njVar = njVarListIterator;
                    q qVar = new q(dVar.f32870c, asVar.f32836c ? asVar.f32835b : null, asVar.f32837d, tVar, cVar, arVar2.f32831c, ayVar, dVar.f32872e);
                    d dVar2 = (d) asVar.f32834a;
                    com.google.android.libraries.navigation.internal.ny.e eVar2 = dVar2.f32868a;
                    if (dVar2.f32869b.a(eVar2.a(), qVar, pVar)) {
                        if (!asVar.f32838e) {
                            asVar.f32838e = true;
                        }
                        eVar2.e(pVar.f32904a.t(), pVar.f32905b);
                        asVar.f32835b.U(pVar.f32904a);
                        asVar.f32836c = true;
                        asVar.f32837d = pVar.f32905b;
                    } else if (asVar.f32838e) {
                        eVar2.b();
                        asVar.f32838e = false;
                    }
                    njVarListIterator = njVar;
                }
            }
        });
    }
}
