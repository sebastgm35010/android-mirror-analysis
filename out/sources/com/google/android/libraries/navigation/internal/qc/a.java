package com.google.android.libraries.navigation.internal.qc;

import com.google.android.libraries.navigation.internal.rm.c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f33239b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33238a = 0;

    public final synchronized int a() {
        return this.f33238a;
    }

    public final void b() {
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f33239b);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a();
        }
    }

    public final synchronized void c(c cVar) {
        this.f33239b.add(cVar);
    }

    public final synchronized void d(c cVar) {
        this.f33239b.remove(cVar);
    }
}
