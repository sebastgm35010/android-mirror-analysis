package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ps.ca;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca f32984a;

    public d(ca caVar) {
        this.f32984a = caVar;
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        com.google.android.libraries.navigation.internal.abx.a aVar = (com.google.android.libraries.navigation.internal.abx.a) com.google.android.libraries.navigation.internal.abx.b.f11167a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        bi biVar = aVar.f15117b;
        com.google.android.libraries.navigation.internal.abx.b bVar = (com.google.android.libraries.navigation.internal.abx.b) biVar;
        bVar.f11170c |= 1;
        bVar.f11171d = true;
        if (!biVar.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.abx.b bVar2 = (com.google.android.libraries.navigation.internal.abx.b) aVar.f15117b;
        bVar2.f11170c |= 2;
        bVar2.f11172e = false;
        com.google.android.libraries.navigation.internal.abx.b bVar3 = (com.google.android.libraries.navigation.internal.abx.b) aVar.v();
        com.google.android.libraries.navigation.internal.acd.a aVar2 = (com.google.android.libraries.navigation.internal.acd.a) com.google.android.libraries.navigation.internal.acd.b.f11410a.q();
        aVar2.E(com.google.android.libraries.navigation.internal.abx.b.f11168b, bVar3);
        agVar.f((com.google.android.libraries.navigation.internal.acd.b) aVar2.v());
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
