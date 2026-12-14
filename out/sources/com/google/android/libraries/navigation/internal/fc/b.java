package com.google.android.libraries.navigation.internal.fc;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.vv.g;
import com.google.android.libraries.navigation.internal.vv.h;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24364b;

    public b(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f24363a = aVar;
        this.f24364b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f24363a).a();
        m mVar = (m) this.f24364b.a();
        g gVar = new g();
        gVar.f38097b = mVar.d();
        gVar.f38098c = blVarA;
        gVar.b(1);
        gVar.f38096a = h.LIFO;
        gVar.c();
        return gVar.a();
    }
}
