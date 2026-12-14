package com.google.android.libraries.navigation.internal.wb;

import com.google.android.libraries.navigation.internal.gb.d;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f38195a;

    public a(b bVar) {
        this.f38195a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        synchronized (this.f38195a) {
            if (!this.f38195a.f38197a.isEmpty()) {
                try {
                    objA = this.f38195a.a();
                } catch (Exception unused) {
                    objA = null;
                }
                if (objA != null) {
                    Iterator it = this.f38195a.f38197a.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).a();
                    }
                }
            }
        }
    }
}
