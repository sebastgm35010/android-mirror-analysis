package com.google.android.libraries.navigation.internal.kw;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class bf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.lv.m f28029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bg f28030b;

    public bf(bg bgVar, com.google.android.libraries.navigation.internal.lv.m mVar) {
        this.f28029a = mVar;
        this.f28030b = bgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.lv.m mVar = this.f28029a;
        com.google.android.libraries.navigation.internal.ku.a aVar = mVar.f28567b;
        boolean zC = aVar.c();
        bg bgVar = this.f28030b;
        if (zC) {
            com.google.android.libraries.navigation.internal.kz.bd bdVar = mVar.f28568c;
            com.google.android.libraries.navigation.internal.kz.ba.j(bdVar);
            com.google.android.libraries.navigation.internal.ku.a aVar2 = bdVar.f28153c;
            if (!aVar2.c()) {
                new Exception();
                bgVar.f28038g.b(aVar2);
                bgVar.f28037f.i();
                return;
            }
            ah ahVar = bgVar.f28038g;
            com.google.android.libraries.navigation.internal.kz.al alVarA = bdVar.a();
            Set set = bgVar.f28035d;
            if (alVarA == null || set == null) {
                new Exception();
                ahVar.b(new com.google.android.libraries.navigation.internal.ku.a(4));
            } else {
                ahVar.f27963c = alVarA;
                ahVar.f27964d = set;
                ahVar.c();
            }
        } else {
            bgVar.f28038g.b(aVar);
        }
        bgVar.f28037f.i();
    }
}
