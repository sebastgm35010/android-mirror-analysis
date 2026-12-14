package com.google.android.libraries.navigation.internal.kw;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ad f27942a;

    public ac(ad adVar) {
        this.f27942a = adVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.kv.i iVar = this.f27942a.f27943a.f27945b;
        iVar.j(iVar.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
