package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class ee extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f39851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f39853c;

    public ee(int i7) {
        bo.d(i7, "initialCapacity");
        this.f39851a = new Object[i7];
        this.f39852b = 0;
    }

    private final void g(int i7) {
        Object[] objArr = this.f39851a;
        int length = objArr.length;
        if (length < i7) {
            this.f39851a = Arrays.copyOf(objArr, ef.f(length, i7));
            this.f39853c = false;
        } else if (this.f39853c) {
            this.f39851a = (Object[]) objArr.clone();
            this.f39853c = false;
        }
    }

    final void a(Object[] objArr, int i7) {
        lf.d(objArr, i7);
        g(this.f39852b + i7);
        System.arraycopy(objArr, 0, this.f39851a, this.f39852b, i7);
        this.f39852b += i7;
    }

    public final void b(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        g(this.f39852b + 1);
        Object[] objArr = this.f39851a;
        int i7 = this.f39852b;
        this.f39852b = i7 + 1;
        objArr[i7] = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ef
    public /* bridge */ /* synthetic */ void c(Object obj) {
        throw null;
    }

    public final void d(Object... objArr) {
        a(objArr, objArr.length);
    }

    public final void e(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            g(this.f39852b + collection.size());
            if (collection instanceof eg) {
                this.f39852b = ((eg) collection).a(this.f39851a, this.f39852b);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }
}
