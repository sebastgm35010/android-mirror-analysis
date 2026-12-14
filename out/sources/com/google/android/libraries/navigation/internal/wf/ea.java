package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
final class ea implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eh f38433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Navigator f38434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.environment.ak f38435c;

    public ea(eh ehVar, Navigator navigator, com.google.android.libraries.navigation.environment.ak akVar) {
        this.f38433a = ehVar;
        this.f38434b = navigator;
        this.f38435c = akVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38433a.a(this.f38434b, this.f38435c);
    }
}
