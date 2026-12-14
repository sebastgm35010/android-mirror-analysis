package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class at implements Serializable, as {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f39447a;

    public at(Object obj) {
        this.f39447a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final boolean a(Object obj) {
        return this.f39447a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final boolean equals(Object obj) {
        if (obj instanceof at) {
            return this.f39447a.equals(((at) obj).f39447a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39447a.hashCode();
    }

    public final String toString() {
        return "Predicates.equalTo(" + this.f39447a.toString() + ")";
    }
}
