package com.google.android.libraries.navigation.internal.eq;

import com.google.android.libraries.navigation.internal.abd.cs;
import com.google.android.libraries.navigation.internal.en.u;
import com.google.android.libraries.navigation.internal.ie.i;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fo;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f24129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f24130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f24131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.et.a f24132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f24133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final br f24134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.er.a f24135g;

    public d(com.google.android.libraries.navigation.internal.er.a aVar, com.google.android.libraries.navigation.internal.et.a aVar2, final com.google.android.libraries.navigation.internal.es.a aVar3, i iVar, Executor executor) {
        ez ezVar = lw.f40155b;
        this.f24129a = new AtomicReference(ezVar);
        this.f24130b = new AtomicReference(ezVar);
        this.f24135g = aVar;
        this.f24132d = aVar2;
        this.f24133e = iVar;
        this.f24131c = executor;
        this.f24134f = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.eq.a
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return new AtomicBoolean(!((cs) aVar3.f24147a.b()).f10123b);
            }
        });
    }

    public final u a(int i7) {
        ez ezVar = (ez) this.f24130b.get();
        if (ezVar.isEmpty()) {
            d();
            if (((AtomicBoolean) this.f24134f.a()).getAndSet(false)) {
                this.f24131c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.eq.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        final d dVar = this.f24127a;
                        dVar.f24133e.a().g(new t() { // from class: com.google.android.libraries.navigation.internal.eq.c
                            @Override // com.google.android.libraries.navigation.internal.nh.t
                            public final void a(m mVar) {
                                dVar.d();
                            }
                        }, dVar.f24131c);
                    }
                });
            }
            ezVar = (ez) this.f24130b.get();
        }
        com.google.android.libraries.navigation.internal.eu.b bVar = (com.google.android.libraries.navigation.internal.eu.b) ezVar.get(Integer.valueOf(i7));
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public final ez b(HashMap map) {
        fo foVarB = this.f24135g.b();
        fs fsVar = new fs();
        fsVar.k(foVarB.x());
        fsVar.k(map.keySet());
        fu fuVarI = fsVar.i();
        HashMap map2 = new HashMap();
        nj njVarListIterator = fuVarI.listIterator();
        while (njVarListIterator.hasNext()) {
            Integer num = (Integer) njVarListIterator.next();
            eg egVarA = foVarB.c(num);
            Integer num2 = (Integer) map.get(num);
            if (num2 != null) {
                map2.put(num2, num);
            } else {
                nj njVarListIterator2 = egVarA.listIterator();
                while (njVarListIterator2.hasNext()) {
                    map2.put((Integer) njVarListIterator2.next(), num);
                }
            }
        }
        return ez.j(map2);
    }

    public final ez c(ez ezVar, HashMap map) {
        u uVar;
        nj njVarListIterator = ezVar.keySet().listIterator();
        while (njVarListIterator.hasNext()) {
            Integer num = (Integer) njVarListIterator.next();
            if (!map.containsKey(num) && (uVar = (u) ezVar.get(num)) != null) {
                map.put(num, new com.google.android.libraries.navigation.internal.eu.a(uVar, com.google.android.libraries.navigation.internal.er.a.c(num.intValue()), com.google.android.libraries.navigation.internal.er.a.d(num.intValue()), com.google.android.libraries.navigation.internal.er.a.e(num.intValue())));
            }
        }
        return ez.j(map);
    }

    public final void d() {
        this.f24130b.set(c((ez) an.h(this.f24135g.a()).e(lw.f40155b), com.google.android.libraries.navigation.internal.et.a.a()));
        this.f24129a.set(b(com.google.android.libraries.navigation.internal.et.a.b()));
    }
}
