package com.google.android.libraries.navigation.internal.kw;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27992b;

    public ao(Object obj, String str) {
        this.f27991a = obj;
        this.f27992b = str;
    }

    public final String a() {
        return this.f27992b + "@" + System.identityHashCode(this.f27991a);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao)) {
            return false;
        }
        ao aoVar = (ao) obj;
        return this.f27991a == aoVar.f27991a && this.f27992b.equals(aoVar.f27992b);
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f27991a) * 31) + this.f27992b.hashCode();
    }
}
