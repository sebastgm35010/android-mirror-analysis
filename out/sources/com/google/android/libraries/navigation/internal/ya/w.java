package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends y implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f39546a = new w();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return f39546a;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.y
    protected final int a(Object obj) {
        return obj.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.ya.y
    protected final boolean b(Object obj, Object obj2) {
        return obj.equals(obj2);
    }
}
