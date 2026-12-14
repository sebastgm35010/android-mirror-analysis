package com.google.android.libraries.navigation.internal.fc;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.vv.g;
import com.google.android.libraries.navigation.internal.vv.h;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24362a;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f24362a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f24362a).a();
        g gVar = new g();
        gVar.f38098c = blVarA;
        gVar.b(1);
        gVar.f38096a = h.LIFO;
        gVar.c();
        return gVar.a();
    }
}
