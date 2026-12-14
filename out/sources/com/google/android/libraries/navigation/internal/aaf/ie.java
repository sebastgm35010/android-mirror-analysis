package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import com.google.android.datatransport.BuildConfig;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class ie extends com.google.android.libraries.navigation.internal.vg.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f6975f = "ie";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vy.c f6976g;

    public ie(Context context, com.google.android.libraries.navigation.internal.kq.l lVar, com.google.android.libraries.navigation.internal.vy.c cVar) {
        super(context, com.google.android.libraries.navigation.internal.ys.bb.f40702b, BuildConfig.VERSION_NAME, lVar);
        this.f6976g = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.vg.c
    public final com.google.android.libraries.navigation.internal.ys.av c(com.google.android.libraries.navigation.internal.aav.b bVar, int i7, int i8) {
        com.google.android.libraries.navigation.internal.ys.av avVarC = super.c(bVar, i7, i8);
        if (com.google.android.libraries.navigation.internal.aeo.g.c()) {
            try {
                String str = (String) ((com.google.android.libraries.navigation.internal.ze.bc) this.f6976g.a()).f42322b;
                if (!str.isEmpty()) {
                    com.google.android.libraries.navigation.internal.adq.a aVar = (com.google.android.libraries.navigation.internal.adq.a) com.google.android.libraries.navigation.internal.adq.b.f15521a.q();
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adq.b bVar2 = (com.google.android.libraries.navigation.internal.adq.b) aVar.f15117b;
                    bVar2.f15523b |= 2;
                    bVar2.f15524c = str;
                    com.google.android.libraries.navigation.internal.adq.b bVar3 = (com.google.android.libraries.navigation.internal.adq.b) aVar.v();
                    if (!avVarC.f15117b.G()) {
                        avVarC.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar = (com.google.android.libraries.navigation.internal.ys.bc) avVarC.f15117b;
                    com.google.android.libraries.navigation.internal.ys.bc bcVar2 = com.google.android.libraries.navigation.internal.ys.bc.f40705a;
                    bVar3.getClass();
                    bcVar.f40729x = bVar3;
                    bcVar.f40707b |= 1073741824;
                }
            } catch (InterruptedException | ExecutionException unused) {
                com.google.android.libraries.navigation.internal.aad.p.f(f6975f, 6);
            }
        }
        return avVarC;
    }

    @Override // com.google.android.libraries.navigation.internal.vg.c
    public final void f(final com.google.android.libraries.navigation.internal.ys.bc bcVar) {
        com.google.android.libraries.navigation.internal.lw.o oVarA = hw.a();
        if (oVarA != null) {
            oVarA.h(new com.google.android.libraries.navigation.internal.lw.m() { // from class: com.google.android.libraries.navigation.internal.aaf.id
                @Override // com.google.android.libraries.navigation.internal.lw.m
                public final void a(Object obj) {
                    this.f6973a.m(bcVar, (com.google.android.libraries.navigation.internal.lx.o) obj);
                }
            });
        }
    }

    final /* synthetic */ void m(com.google.android.libraries.navigation.internal.ys.bc bcVar, com.google.android.libraries.navigation.internal.lx.o oVar) {
        if (oVar.a()) {
            super.f(bcVar);
        }
    }
}
