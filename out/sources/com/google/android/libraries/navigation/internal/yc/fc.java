package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class fc implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ez f39885a;

    public fc(ez ezVar) {
        this.f39885a = ezVar;
    }

    Object readResolve() {
        return this.f39885a.keySet();
    }
}
