package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class an<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public static an h(Object obj) {
        return obj == null ? a.f39427a : new aw(obj);
    }

    public static an i(Object obj) {
        ar.q(obj);
        return new aw(obj);
    }

    public abstract an a(an anVar);

    public abstract an b(aa aaVar);

    public abstract Object c();

    public abstract Object d(br brVar);

    public abstract Object e(Object obj);

    public abstract boolean equals(Object obj);

    public abstract Object f();

    public abstract boolean g();

    public abstract int hashCode();

    public abstract String toString();
}
