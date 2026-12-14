package com.google.android.libraries.navigation.internal.ow;

import android.util.SparseArray;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes4.dex */
final class cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f30546a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseIntArray f30547b = new SparseIntArray();

    private final synchronized void e(int i7) {
        if (this.f30547b.indexOfKey(i7) >= 0) {
            this.f30546a.delete(this.f30547b.get(i7));
            this.f30547b.delete(i7);
        }
    }

    final synchronized bc a(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        return (bc) this.f30546a.get(System.identityHashCode(edVar));
    }

    final synchronized void b(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ace.ed edVar2) {
        try {
            int iIdentityHashCode = System.identityHashCode(edVar);
            int iIdentityHashCode2 = System.identityHashCode(edVar2);
            e(iIdentityHashCode);
            if (this.f30546a.indexOfKey(iIdentityHashCode) >= 0) {
                this.f30546a.put(iIdentityHashCode2, (bc) this.f30546a.get(iIdentityHashCode));
            }
            this.f30547b.put(iIdentityHashCode, iIdentityHashCode2);
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void c(com.google.android.libraries.navigation.internal.ace.ed edVar, bc bcVar) {
        this.f30546a.put(System.identityHashCode(edVar), bcVar);
    }

    final synchronized void d(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        int iIdentityHashCode = System.identityHashCode(edVar);
        e(iIdentityHashCode);
        this.f30546a.delete(iIdentityHashCode);
    }
}
