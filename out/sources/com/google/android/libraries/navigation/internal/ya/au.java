package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class au implements Serializable, as {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final as f39448a;

    public au(as asVar) {
        this.f39448a = asVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final boolean a(Object obj) {
        return !this.f39448a.a(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final boolean equals(Object obj) {
        if (obj instanceof au) {
            return this.f39448a.equals(((au) obj).f39448a);
        }
        return false;
    }

    public final int hashCode() {
        return ~this.f39448a.hashCode();
    }

    public final String toString() {
        return "Predicates.not(" + String.valueOf(this.f39448a) + ")";
    }
}
