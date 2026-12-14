package com.google.android.libraries.navigation.internal.wf;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f38284e;

    public au(int i7, Class cls, at atVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, atVar, apVar);
        this.f38284e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.di.o oVar;
        if (this.f38284e != 0) {
            at atVar = (at) this.f26733b;
            if (atVar.f38282b) {
                return;
            }
            atVar.f38281a.ag().c();
            atVar.f38282b = true;
            return;
        }
        at atVar2 = (at) this.f26733b;
        com.google.android.libraries.navigation.internal.di.p pVar = (com.google.android.libraries.navigation.internal.di.p) aVar;
        if (pVar.d() == null || (oVar = pVar.d().f22712j) == null) {
            return;
        }
        atVar2.f(com.google.android.libraries.navigation.internal.di.q.a(oVar));
    }
}
