package com.google.android.libraries.navigation.internal.to;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
final class m implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f36703a;

    public m(p pVar) {
        this.f36703a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bb a() {
        p pVar = this.f36703a;
        com.google.android.libraries.navigation.internal.tp.a aVar = pVar.f36715j;
        if (aVar == null) {
            return bb.SHOW_NONE;
        }
        com.google.android.libraries.navigation.internal.ej.g gVar = aVar.f23977d;
        if (gVar != null) {
            return ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23955b;
        }
        bb bbVar = pVar.f36711f;
        if (bbVar != null) {
            return bbVar;
        }
        if (aVar.f23978e != com.google.android.libraries.navigation.internal.ej.d.NO_SEARCH) {
            return bb.SHOW_NONE;
        }
        if (aVar.b() == al.WALK && ((com.google.android.libraries.navigation.internal.aef.al) pVar.f36716k.a()).f16367d) {
            return bb.SHOW_NONE;
        }
        return pVar.f36707b.f29384u.i() ? bb.SHOW_ALL : bb.SHOW_ALTERNATES_ONLY;
    }
}
