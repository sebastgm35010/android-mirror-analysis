package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class bj extends com.google.android.libraries.navigation.internal.gb.m {
    public bj(com.google.android.libraries.navigation.internal.gb.f fVar) {
        super(com.google.android.libraries.navigation.internal.gb.l.GL_LABEL, fVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.m
    protected final /* bridge */ /* synthetic */ void g(Object obj) {
        ((ai) obj).D(4);
    }

    public final void j() {
        f(0);
    }

    public final void k(ai aiVar) {
        if (super.d(aiVar.z()) == null) {
            aiVar.C(4);
            super.e(aiVar.z(), aiVar);
        }
    }

    public final void l(int i7) {
        super.i(i7);
    }

    public final synchronized ai m(long j7) {
        ai aiVar;
        aiVar = (ai) super.d(j7);
        if (aiVar != null) {
            aiVar.C(1);
        }
        return aiVar;
    }
}
