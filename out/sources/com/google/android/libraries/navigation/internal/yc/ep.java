package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ep implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f39863a;

    public ep(Object[] objArr) {
        this.f39863a = objArr;
    }

    Object readResolve() {
        return er.p(this.f39863a);
    }
}
