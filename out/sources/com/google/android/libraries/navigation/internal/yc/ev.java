package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ev {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f39872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    eu f39874c;

    public ev() {
        this(4);
    }

    private final ez g(boolean z6) {
        eu euVar;
        eu euVar2;
        if (z6 && (euVar2 = this.f39874c) != null) {
            throw euVar2.a();
        }
        lw lwVarQ = lw.q(this.f39873b, this.f39872a, this);
        if (!z6 || (euVar = this.f39874c) == null) {
            return lwVarQ;
        }
        throw euVar.a();
    }

    private final void h(int i7) {
        Object[] objArr = this.f39872a;
        int length = objArr.length;
        int i8 = i7 + i7;
        if (i8 > length) {
            this.f39872a = Arrays.copyOf(objArr, ef.f(length, i8));
        }
    }

    public ev a(Iterable iterable) {
        if (iterable instanceof Collection) {
            h(this.f39873b + ((Collection) iterable).size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            f((Map.Entry) it.next());
        }
        return this;
    }

    public final ev b(Map map) {
        return a(map.entrySet());
    }

    public final ez c() {
        return g(false);
    }

    public ez d() {
        return g(true);
    }

    public void e(Object obj, Object obj2) {
        h(this.f39873b + 1);
        bo.a(obj, obj2);
        Object[] objArr = this.f39872a;
        int i7 = this.f39873b;
        int i8 = i7 + i7;
        objArr[i8] = obj;
        objArr[i8 + 1] = obj2;
        this.f39873b = i7 + 1;
    }

    public void f(Map.Entry entry) {
        e(entry.getKey(), entry.getValue());
    }

    public ev(int i7) {
        this.f39872a = new Object[i7 + i7];
        this.f39873b = 0;
    }
}
