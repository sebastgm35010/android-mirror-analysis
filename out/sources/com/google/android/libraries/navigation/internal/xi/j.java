package com.google.android.libraries.navigation.internal.xi;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nk;
import com.google.android.libraries.navigation.internal.ze.av;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.ze.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f39263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f39264b;

    public j(List list, Executor executor) {
        this.f39263a = list;
        this.f39264b = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.t
    public final /* bridge */ /* synthetic */ bh a(Object obj) throws Exception {
        ar arVar = (ar) obj;
        final int i7 = ((lr) this.f39263a).f40144c;
        final ArrayList arrayList = new ArrayList(i7);
        nk it = ((er) this.f39263a).iterator();
        while (it.hasNext()) {
            arrayList.add(((e) it.next()).b());
        }
        com.google.android.libraries.navigation.internal.ze.t tVarD = com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.h
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj2) {
                final cy cyVar = (cy) obj2;
                final List list = arrayList;
                av avVar = new av(false, er.n(list));
                final j jVar = this.f39257a;
                final int i8 = i7;
                return new com.google.android.libraries.navigation.internal.ze.ab(avVar.f42317b, avVar.f42316a, jVar.f39264b, com.google.android.libraries.navigation.internal.xt.ak.c(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.g
                    @Override // com.google.android.libraries.navigation.internal.ze.s
                    public final bh a() {
                        bh bhVarG = ax.g(cyVar);
                        for (int i9 = 0; i9 < i8; i9++) {
                            if (((Boolean) ax.l((Future) list.get(i9))).booleanValue()) {
                                final e eVar = (e) jVar.f39263a.get(i9);
                                bhVarG = com.google.android.libraries.navigation.internal.ze.j.i(bhVarG, com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.f
                                    @Override // com.google.android.libraries.navigation.internal.ze.t
                                    public final bh a(Object obj3) {
                                        return eVar.c();
                                    }
                                }), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                            }
                        }
                        return bhVarG;
                    }
                }));
            }
        });
        com.google.android.libraries.navigation.internal.ze.ac acVar = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;
        return com.google.android.libraries.navigation.internal.ze.j.i(arVar.a(tVarD, acVar), com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.i
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj2) {
                int i8 = i7;
                ArrayList arrayList2 = new ArrayList(i8);
                for (int i9 = 0; i9 < i8; i9++) {
                    if (((Boolean) ax.l((Future) arrayList.get(i9))).booleanValue()) {
                        arrayList2.add(((e) this.f39260a.f39263a.get(i9)).a());
                    }
                }
                return ax.a(arrayList2).a(new com.google.android.libraries.navigation.internal.ze.u(), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
            }
        }), acVar);
    }
}
