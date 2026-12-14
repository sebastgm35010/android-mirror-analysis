package com.google.android.libraries.navigation.internal.ez;

import com.google.android.libraries.navigation.internal.adf.b;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Exception {
    public a(com.google.android.libraries.navigation.internal.ade.a aVar) {
        ar.a(aVar != com.google.android.libraries.navigation.internal.ade.a.OK);
        com.google.android.libraries.navigation.internal.adf.a aVar2 = (com.google.android.libraries.navigation.internal.adf.a) b.f14990a.q();
        int i7 = aVar.f14989s;
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        b bVar = (b) aVar2.f15117b;
        bVar.f14992b |= 8;
        bVar.f14995e = i7;
    }

    public a(com.google.android.libraries.navigation.internal.ade.a aVar, String str) {
        super(str);
        ar.a(aVar != com.google.android.libraries.navigation.internal.ade.a.OK);
        com.google.android.libraries.navigation.internal.adf.a aVar2 = (com.google.android.libraries.navigation.internal.adf.a) b.f14990a.q();
        int i7 = aVar.f14989s;
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        bi biVar = aVar2.f15117b;
        b bVar = (b) biVar;
        bVar.f14992b |= 8;
        bVar.f14995e = i7;
        if (!biVar.G()) {
            aVar2.x();
        }
        b bVar2 = (b) aVar2.f15117b;
        bVar2.f14992b |= 4;
        bVar2.f14994d = str;
    }

    public a(com.google.android.libraries.navigation.internal.ade.a aVar, Throwable th) {
        super(th);
        ar.a(aVar != com.google.android.libraries.navigation.internal.ade.a.OK);
        com.google.android.libraries.navigation.internal.adf.a aVar2 = (com.google.android.libraries.navigation.internal.adf.a) b.f14990a.q();
        int i7 = aVar.f14989s;
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        b bVar = (b) aVar2.f15117b;
        bVar.f14992b |= 8;
        bVar.f14995e = i7;
        String string = th.toString();
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        b bVar2 = (b) aVar2.f15117b;
        string.getClass();
        bVar2.f14992b |= 4;
        bVar2.f14994d = string;
    }
}
