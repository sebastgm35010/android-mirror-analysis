package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class ba extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2567e;

    public ba(int i7, Class cls, av avVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, avVar, apVar);
        this.f2567e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f2567e == 0) {
            throw null;
        }
        az azVar = ((av) this.f26733b).f2546a;
        boolean z6 = ((com.google.android.libraries.navigation.internal.eb.c) aVar).f23626a;
        azVar.f2555d = z6;
        au auVar = azVar.f2554c;
        if (z6) {
            ((com.google.android.libraries.navigation.internal.kb.j) auVar.f2544a.a(com.google.android.libraries.navigation.internal.kd.c.f27476a)).b(at.a(1));
        } else {
            ((com.google.android.libraries.navigation.internal.kb.j) auVar.f2544a.a(com.google.android.libraries.navigation.internal.kd.c.f27476a)).b(at.a(2));
        }
    }
}
