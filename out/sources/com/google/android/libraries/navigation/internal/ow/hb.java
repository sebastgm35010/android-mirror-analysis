package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class hb implements com.google.android.libraries.navigation.internal.nu.at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f30851a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f30852b = new ArrayList();

    final void a(Runnable runnable) {
        boolean z6;
        synchronized (this) {
            try {
                z6 = this.f30851a;
                if (!z6) {
                    List list = this.f30852b;
                    com.google.android.libraries.navigation.internal.ya.ar.q(list);
                    list.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            runnable.run();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.at
    public final void j(com.google.android.libraries.navigation.internal.acg.bo boVar) {
        List list;
        synchronized (this) {
            try {
                list = null;
                if (!this.f30851a) {
                    List list2 = this.f30852b;
                    this.f30852b = null;
                    list = list2;
                }
                this.f30851a = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }
}
