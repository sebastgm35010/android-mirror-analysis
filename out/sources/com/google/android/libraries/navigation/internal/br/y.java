package com.google.android.libraries.navigation.internal.br;

import com.google.android.libraries.navigation.internal.aco.ej;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.libraries.navigation.internal.nu.ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ej f20873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.nu.n f20874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ab f20875c;

    public y(ab abVar, ej ejVar, com.google.android.libraries.navigation.internal.nu.n nVar) {
        this.f20873a = ejVar;
        this.f20874b = nVar;
        this.f20875c = abVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        ab abVar = this.f20875c;
        final com.google.android.libraries.navigation.internal.bp.al alVar = abVar.f20761r;
        abVar.f20759p.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.br.x
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.bp.al alVar2 = alVar;
                y yVar = this.f20871a;
                alVar2.a(yVar.f20873a, yVar.f20874b.b());
            }
        });
    }
}
