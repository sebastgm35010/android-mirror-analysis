package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bv implements Serializable, br {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f39519a;

    public bv(Object obj) {
        this.f39519a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final Object a() {
        return this.f39519a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bv) {
            return am.a(this.f39519a, ((bv) obj).f39519a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f39519a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + String.valueOf(this.f39519a) + ")";
    }
}
