package com.google.android.libraries.navigation.internal.qd;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f33573a = new ArrayList();

    public final void a() {
        ArrayList arrayList;
        synchronized (this.f33573a) {
            try {
                arrayList = new ArrayList(this.f33573a.size());
                int i7 = 0;
                while (i7 < this.f33573a.size()) {
                    com.google.android.libraries.navigation.internal.pl.v vVar = (com.google.android.libraries.navigation.internal.pl.v) ((WeakReference) this.f33573a.get(i7)).get();
                    if (vVar != null) {
                        arrayList.add(vVar);
                    } else {
                        this.f33573a.remove(i7);
                        i7--;
                    }
                    i7++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.pl.v) it.next()).a();
        }
    }

    public final void b(com.google.android.libraries.navigation.internal.pl.v vVar) {
        synchronized (this.f33573a) {
            this.f33573a.add(new WeakReference(vVar));
        }
    }
}
