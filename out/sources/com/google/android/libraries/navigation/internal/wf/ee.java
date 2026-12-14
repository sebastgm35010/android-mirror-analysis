package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.Navigator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ee implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f38442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Navigator f38443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.environment.ak f38444c;

    public ee(List list, Navigator navigator, com.google.android.libraries.navigation.environment.ak akVar) {
        this.f38442a = list;
        this.f38443b = navigator;
        this.f38444c = akVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f38442a.iterator();
        while (it.hasNext()) {
            ((eh) it.next()).a(this.f38443b, this.f38444c);
        }
    }
}
