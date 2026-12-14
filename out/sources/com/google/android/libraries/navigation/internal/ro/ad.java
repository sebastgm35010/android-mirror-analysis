package com.google.android.libraries.navigation.internal.ro;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class ad implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f34208a;

    public ad(ae aeVar) {
        this.f34208a = aeVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        dv dvVar = this.f34208a.f34225n;
        if (dvVar != null) {
            return dvVar.f34510k;
        }
        return null;
    }
}
