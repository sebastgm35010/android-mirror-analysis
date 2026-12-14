package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class fd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ey f38486a;

    public fd(ey eyVar) {
        this.f38486a = eyVar;
    }

    public final void a(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        try {
            this.f38486a.a(bdVar);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
