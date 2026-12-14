package com.google.android.libraries.navigation.internal.ii;

import com.google.android.libraries.navigation.internal.abb.ll;
import com.google.android.libraries.navigation.internal.abd.dd;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.be;
import com.google.android.libraries.navigation.internal.aef.ca;
import com.google.android.libraries.navigation.internal.ig.aa;
import com.google.android.libraries.navigation.internal.ig.bf;
import com.google.android.libraries.navigation.internal.ig.cg;
import com.google.android.libraries.navigation.internal.ig.t;
import com.google.android.libraries.navigation.internal.na.p;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26337d;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f26334a = aVar;
        this.f26335b = aVar2;
        this.f26336c = aVar3;
        this.f26337d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        ll llVarA = ((bf) this.f26334a).a();
        be beVarA = ((t) this.f26335b).a();
        ca caVarA = ((aa) this.f26336c).a();
        dd ddVarA = ((cg) this.f26337d).a();
        com.google.android.libraries.navigation.internal.na.a aVar = (com.google.android.libraries.navigation.internal.na.a) com.google.android.libraries.navigation.internal.na.b.f29178a.q();
        com.google.android.libraries.navigation.internal.na.g gVar = (com.google.android.libraries.navigation.internal.na.g) com.google.android.libraries.navigation.internal.na.h.f29185a.q();
        boolean z6 = llVarA.f9334e;
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        bi biVar = gVar.f15117b;
        com.google.android.libraries.navigation.internal.na.h hVar = (com.google.android.libraries.navigation.internal.na.h) biVar;
        hVar.f29187b |= 1;
        hVar.f29188c = z6;
        int i7 = llVarA.f9333d;
        if (!biVar.G()) {
            gVar.x();
        }
        bi biVar2 = gVar.f15117b;
        com.google.android.libraries.navigation.internal.na.h hVar2 = (com.google.android.libraries.navigation.internal.na.h) biVar2;
        hVar2.f29187b |= 2;
        hVar2.f29189d = i7;
        String str = llVarA.f9331b;
        if (!biVar2.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.na.h hVar3 = (com.google.android.libraries.navigation.internal.na.h) gVar.f15117b;
        str.getClass();
        hVar3.f29187b |= 4;
        hVar3.f29190e = str;
        String str2 = llVarA.f9332c;
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.na.h hVar4 = (com.google.android.libraries.navigation.internal.na.h) gVar.f15117b;
        str2.getClass();
        hVar4.f29187b |= 8;
        hVar4.f29191f = str2;
        com.google.android.libraries.navigation.internal.na.h hVar5 = (com.google.android.libraries.navigation.internal.na.h) gVar.v();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.na.b bVar = (com.google.android.libraries.navigation.internal.na.b) aVar.f15117b;
        hVar5.getClass();
        bVar.f29181c = hVar5;
        bVar.f29180b |= 1;
        p pVarA = a.a(beVarA);
        bb bbVar = (bb) pVarA.H(5);
        bbVar.z(pVarA);
        com.google.android.libraries.navigation.internal.na.k kVar = (com.google.android.libraries.navigation.internal.na.k) bbVar;
        int i8 = h.f26341c;
        kVar.z(b.a(caVarA));
        kVar.z(c.a(ddVarA));
        p pVar = (p) kVar.v();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.na.b bVar2 = (com.google.android.libraries.navigation.internal.na.b) aVar.f15117b;
        pVar.getClass();
        bVar2.f29182d = pVar;
        bVar2.f29180b |= 2;
        com.google.android.libraries.navigation.internal.na.b bVar3 = (com.google.android.libraries.navigation.internal.na.b) aVar.v();
        com.google.android.libraries.navigation.internal.ael.j.d(bVar3);
        return bVar3;
    }
}
