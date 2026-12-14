package com.google.android.libraries.navigation.internal.fc;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.vv.g;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24366b;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f24365a = aVar;
        this.f24366b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f24365a).a();
        m mVar = (m) this.f24366b.a();
        g gVar = new g();
        gVar.f38097b = mVar.d();
        gVar.c();
        gVar.b(2);
        gVar.f38098c = blVarA;
        return gVar.a();
    }
}
