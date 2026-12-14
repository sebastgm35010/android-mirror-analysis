package com.google.android.libraries.navigation.internal.aeu;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.ba f18821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f18822b;

    public ei(com.google.android.libraries.navigation.internal.aer.ba baVar, Object obj) {
        this.f18821a = baVar;
        this.f18822b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ei.class == obj.getClass()) {
            ei eiVar = (ei) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(this.f18821a, eiVar.f18821a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18822b, eiVar.f18822b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18821a, this.f18822b});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g(com.umeng.analytics.pro.f.M, this.f18821a);
        akVarB.g("config", this.f18822b);
        return akVarB.toString();
    }
}
