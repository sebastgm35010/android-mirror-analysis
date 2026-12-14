package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class fg implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ez f39890a;

    public fg(ez ezVar) {
        this.f39890a = ezVar;
    }

    Object readResolve() {
        return this.f39890a.values();
    }
}
