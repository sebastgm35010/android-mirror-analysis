package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.adh.bi;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements x {
    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        com.google.android.libraries.navigation.internal.abw.a aVar = (com.google.android.libraries.navigation.internal.abw.a) com.google.android.libraries.navigation.internal.abw.d.f11160a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        bi biVar = aVar.f15117b;
        com.google.android.libraries.navigation.internal.abw.d dVar2 = (com.google.android.libraries.navigation.internal.abw.d) biVar;
        dVar2.f11163c |= 256;
        dVar2.f11165e = true;
        int i7 = com.google.android.libraries.navigation.internal.abw.c.f11158d;
        if (!biVar.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.abw.d dVar3 = (com.google.android.libraries.navigation.internal.abw.d) aVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        dVar3.f11164d = i8;
        dVar3.f11163c |= 1;
        com.google.android.libraries.navigation.internal.acd.a aVar2 = (com.google.android.libraries.navigation.internal.acd.a) com.google.android.libraries.navigation.internal.acd.b.f11410a.q();
        aVar2.E(com.google.android.libraries.navigation.internal.abw.d.f11161b, (com.google.android.libraries.navigation.internal.abw.d) aVar.v());
        agVar.f((com.google.android.libraries.navigation.internal.acd.b) aVar2.v());
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
