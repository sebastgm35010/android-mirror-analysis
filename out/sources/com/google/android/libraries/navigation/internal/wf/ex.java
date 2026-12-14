package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationTransactionRecorder;

/* JADX INFO: loaded from: classes4.dex */
final class ex implements com.google.android.libraries.navigation.internal.wi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fg f38480a;

    public ex(fg fgVar) {
        this.f38480a = fgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void a(com.google.android.libraries.navigation.internal.wi.b bVar) {
        synchronized (fg.f38489a) {
            if (((com.google.android.libraries.navigation.internal.wi.a) bVar).f38681a) {
                try {
                    fg fgVar = this.f38480a;
                    fgVar.i(fgVar.f38501m, false);
                } catch (NavigationTransactionRecorder.TransactionException unused) {
                }
            }
            this.f38480a.f38501m = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void b() {
    }
}
