package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;

/* JADX INFO: loaded from: classes4.dex */
final class r implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aei.a f21858a;

    public r(com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f21858a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.nu.au auVar = (com.google.android.libraries.navigation.internal.nu.au) this.f21858a.a();
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        com.google.android.libraries.navigation.internal.ace.ar arVar = (com.google.android.libraries.navigation.internal.ace.ar) com.google.android.libraries.navigation.internal.ace.ay.f11519a.q();
        if (!arVar.f15117b.G()) {
            arVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = arVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.ay ayVar = (com.google.android.libraries.navigation.internal.ace.ay) biVar;
        ayVar.f11521b |= 4;
        ayVar.f11526g = 0;
        if (!biVar.G()) {
            arVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ay ayVar2 = (com.google.android.libraries.navigation.internal.ace.ay) arVar.f15117b;
        ayVar2.f11521b |= 32;
        ayVar2.f11529j = "";
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.ay ayVar3 = (com.google.android.libraries.navigation.internal.ace.ay) arVar.v();
        ayVar3.getClass();
        dbVar2.f11768d = ayVar3;
        dbVar2.f11766b |= 2;
        fvVar.c(daVar);
        return auVar.a((fy) fvVar.v());
    }
}
