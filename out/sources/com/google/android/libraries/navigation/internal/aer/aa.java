package com.google.android.libraries.navigation.internal.aer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aa extends bf {
    protected aa() {
    }

    public abstract bf a();

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("delegate", a());
        return akVarB.toString();
    }
}
