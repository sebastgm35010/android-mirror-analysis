package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ft implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f39911a;

    public ft(Object[] objArr) {
        this.f39911a = objArr;
    }

    Object readResolve() {
        return fu.o(this.f39911a);
    }
}
