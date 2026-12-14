package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
final class bf implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f35006a;

    public bf(bi biVar) {
        this.f35006a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        com.google.android.libraries.navigation.internal.sn.s sVar = (com.google.android.libraries.navigation.internal.sn.s) mVar.c();
        if (sVar instanceof com.google.android.libraries.navigation.internal.sn.y) {
            com.google.android.libraries.navigation.internal.sn.y yVar = (com.google.android.libraries.navigation.internal.sn.y) sVar;
            this.f35006a.f35012a = new bg(yVar.f35926a.f14248g, yVar.f35927b);
        }
    }
}
