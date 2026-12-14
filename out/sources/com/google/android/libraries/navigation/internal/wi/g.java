package com.google.android.libraries.navigation.internal.wi;

import com.google.android.libraries.navigation.internal.adh.bs;
import com.google.android.libraries.navigation.internal.adn.l;
import com.google.android.libraries.navigation.internal.adn.m;
import com.google.android.libraries.navigation.internal.adn.n;
import com.google.android.libraries.navigation.internal.gs.i;
import com.google.android.libraries.navigation.internal.gs.o;
import com.google.android.libraries.navigation.internal.hi.y;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f38688a;

    public g(h hVar) {
        this.f38688a = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(i iVar, o oVar) {
        synchronized (this.f38688a) {
            this.f38688a.f38695g = false;
            this.f38688a.d(oVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(i iVar, Object obj) {
        l lVar = (l) obj;
        synchronized (this.f38688a) {
            try {
                int iA = n.a(lVar.f15428c);
                if (iA == 0) {
                    iA = n.f15442e;
                }
                if (iA != n.f15439b) {
                    this.f38688a.f38695g = false;
                    this.f38688a.d(o.f25222j);
                    return;
                }
                h hVar = this.f38688a;
                hVar.f38690b = lVar.f15430e;
                bs bsVar = new bs(lVar.f15429d, l.f15425a);
                hVar.f38691c = new a(bsVar.contains(m.CONTRACT_HAPPY_MEAL), bsVar.contains(m.ALLOWLIST_TOS), this.f38688a.f38690b);
                this.f38688a.f38695g = false;
                h hVar2 = this.f38688a;
                b bVar = hVar2.f38691c;
                com.google.android.libraries.navigation.internal.hi.d dVar = hVar2.f38689a;
                dVar.n(y.be, ((a) bVar).f38681a);
                dVar.n(y.bd, ((a) bVar).f38682b);
                dVar.q(y.bf, ((a) bVar).f38683c);
                h hVar3 = this.f38688a;
                hVar3.e(hVar3.f38691c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
