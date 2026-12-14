package com.google.android.libraries.navigation.internal.dd;

import com.google.android.libraries.navigation.internal.abb.ks;
import com.google.android.libraries.navigation.internal.abb.ku;
import com.google.android.libraries.navigation.internal.abb.kv;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bt;
import com.google.android.libraries.navigation.internal.aeg.y;
import com.google.android.libraries.navigation.internal.aeg.z;
import com.google.android.libraries.navigation.internal.hi.t;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f22435a;

    public g(h hVar) {
        this.f22435a = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        this.f22435a.f22447k = ku.f9263b;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        kv kvVar = (kv) obj;
        int iA = ku.a(kvVar.f9268c);
        if (iA == 0) {
            iA = ku.f9262a;
        }
        if (iA != ku.f9262a) {
            this.f22435a.f22447k = ku.f9263b;
            return;
        }
        this.f22435a.a(kvVar);
        h hVar = this.f22435a;
        t tVar = h.f22437b;
        ks ksVar = (ks) kv.f9265a.q();
        int i7 = hVar.f22447k;
        if (!ksVar.f15117b.G()) {
            ksVar.x();
        }
        kv kvVar2 = (kv) ksVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        kvVar2.f9268c = i8;
        kvVar2.f9267b |= 1;
        for (int i9 = 0; i9 < 6; i9++) {
            long j7 = hVar.f22443g[i9];
            if (!ksVar.f15117b.G()) {
                ksVar.x();
            }
            kv kvVar3 = (kv) ksVar.f15117b;
            bt btVar = kvVar3.f9269d;
            if (!btVar.c()) {
                kvVar3.f9269d = bi.x(btVar);
            }
            kvVar3.f9269d.f(j7);
        }
        if (hVar.f22439c != null) {
            y yVar = (y) z.f18100a.q();
            int iO = hVar.f22439c.o();
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            z zVar = (z) yVar.f15117b;
            zVar.f18102b |= 1;
            zVar.f18103c = iO;
            int iQ = hVar.f22439c.q();
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            z zVar2 = (z) yVar.f15117b;
            zVar2.f18102b |= 2;
            zVar2.f18104d = iQ;
            if (!ksVar.f15117b.G()) {
                ksVar.x();
            }
            kv kvVar4 = (kv) ksVar.f15117b;
            z zVar3 = (z) yVar.v();
            zVar3.getClass();
            kvVar4.f9270e = zVar3;
            kvVar4.f9267b |= 2;
        }
        int i10 = hVar.f22442f;
        if (!ksVar.f15117b.G()) {
            ksVar.x();
        }
        bi biVar = ksVar.f15117b;
        kv kvVar5 = (kv) biVar;
        kvVar5.f9267b |= 4;
        kvVar5.f9271f = i10;
        int i11 = hVar.f22441e;
        if (!biVar.G()) {
            ksVar.x();
        }
        com.google.android.libraries.navigation.internal.hi.d dVar = hVar.f22444h;
        kv kvVar6 = (kv) ksVar.f15117b;
        kvVar6.f9267b |= 8;
        kvVar6.f9272g = i11;
        dVar.r(tVar, (kv) ksVar.v());
    }
}
