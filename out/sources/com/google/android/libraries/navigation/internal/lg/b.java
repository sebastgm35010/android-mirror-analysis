package com.google.android.libraries.navigation.internal.lg;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f28281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f28282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f28283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ i f28284d;

    public b(i iVar, Activity activity, Bundle bundle, Bundle bundle2) {
        this.f28281a = activity;
        this.f28282b = bundle;
        this.f28283c = bundle2;
        this.f28284d = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.h
    public final int a() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.h
    public final void b() {
        this.f28284d.f28296a.e(this.f28281a, this.f28282b, this.f28283c);
    }
}
