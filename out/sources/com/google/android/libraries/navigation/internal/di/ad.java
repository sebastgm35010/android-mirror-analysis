package com.google.android.libraries.navigation.internal.di;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22595b;

    public ad(String str, int i7) {
        this.f22594a = str;
        this.f22595b = i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ad)) {
            return false;
        }
        ad adVar = (ad) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f22594a, adVar.f22594a) && this.f22595b == adVar.f22595b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22594a, Integer.valueOf(this.f22595b)});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("displayName", this.f22594a);
        return akVarB.toString();
    }
}
