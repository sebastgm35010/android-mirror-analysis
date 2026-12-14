package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends y implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f39547a = new x();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return f39547a;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.y
    protected final int a(Object obj) {
        return System.identityHashCode(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ya.y
    protected final boolean b(Object obj, Object obj2) {
        return false;
    }
}
