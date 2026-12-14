package com.google.android.libraries.navigation.internal.aeu;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f18861a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.aer.r f18862b = com.google.android.libraries.navigation.internal.aer.r.IDLE;

    final void a(com.google.android.libraries.navigation.internal.aer.r rVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(rVar, "newState");
        if (this.f18862b == rVar || this.f18862b == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return;
        }
        this.f18862b = rVar;
        if (this.f18861a.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.f18861a;
        this.f18861a = new ArrayList();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }
}
