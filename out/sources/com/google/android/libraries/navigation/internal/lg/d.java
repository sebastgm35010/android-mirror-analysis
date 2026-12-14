package com.google.android.libraries.navigation.internal.lg;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FrameLayout f28287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LayoutInflater f28288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ViewGroup f28289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f28290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ i f28291e;

    public d(i iVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f28287a = frameLayout;
        this.f28288b = layoutInflater;
        this.f28289c = viewGroup;
        this.f28290d = bundle;
        this.f28291e = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.h
    public final int a() {
        return 2;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.h
    public final void b() {
        this.f28287a.removeAllViews();
        this.f28287a.addView(this.f28291e.f28296a.a(this.f28288b, this.f28289c, this.f28290d));
    }
}
