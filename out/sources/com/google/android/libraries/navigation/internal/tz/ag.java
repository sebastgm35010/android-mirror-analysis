package com.google.android.libraries.navigation.internal.tz;

/* JADX INFO: loaded from: classes4.dex */
final class ag implements com.google.android.libraries.navigation.internal.rc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f37054a;

    public ag(ah ahVar) {
        this.f37054a = ahVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.o
    public final void j(com.google.android.libraries.navigation.internal.sn.m mVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        com.google.android.libraries.navigation.internal.rg.b bVarC = mVar.c();
        int i7 = bVarC.f34054b.H;
        int i8 = bVarC.f34060h;
        if (i8 == -1 || i8 > i7) {
            i8 = 0;
        }
        ah ahVar = this.f37054a;
        int i9 = i7 - i8;
        if (ahVar.f37056y != i9) {
            ahVar.f37056y = i9;
            ahVar.Q(ahVar.Z(i9));
            this.f37054a.Y();
        }
    }
}
