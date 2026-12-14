package com.google.android.libraries.navigation.internal.aer;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ba extends ap {
    public bs b(Map map) {
        throw null;
    }

    public abstract String c();

    public abstract void d();

    public abstract void e();

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g(com.umeng.analytics.pro.bc.by, c());
        return akVarB.c("priority", 5).e("available", true).toString();
    }
}
