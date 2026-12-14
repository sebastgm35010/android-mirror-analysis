package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gb.o f31337a;

    public ak(com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.gb.n nVar) {
        this.f31337a = new aj(this, fVar, nVar);
    }

    protected abstract al b();

    protected final al c() {
        al alVar = (al) this.f31337a.c();
        alVar.f31349l = this.f31337a;
        return alVar;
    }
}
