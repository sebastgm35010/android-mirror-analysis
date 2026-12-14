package com.google.android.libraries.navigation.internal.mk;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f28715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cs f28716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ag f28717c;

    public ae(ag agVar, View view, cs csVar) {
        this.f28715a = view;
        this.f28716b = csVar;
        this.f28717c = agVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cs csVar;
        af afVar = this.f28717c.f28724g;
        if (afVar == null || (csVar = this.f28716b) == null) {
            return;
        }
        afVar.a(this.f28715a, csVar);
    }
}
