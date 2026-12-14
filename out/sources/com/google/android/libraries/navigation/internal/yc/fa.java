package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class fa implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ez f39884a;

    public fa(ez ezVar) {
        this.f39884a = ezVar;
    }

    Object readResolve() {
        return this.f39884a.entrySet();
    }
}
