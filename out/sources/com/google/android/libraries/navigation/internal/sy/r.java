package com.google.android.libraries.navigation.internal.sy;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r {
    public abstract com.google.android.libraries.navigation.internal.adh.x a();

    public abstract String b();

    public final String toString() {
        com.google.android.libraries.navigation.internal.adh.x xVarA = a();
        if (xVarA == null || com.google.android.libraries.navigation.internal.adh.x.f15339b.equals(xVarA)) {
            return b();
        }
        return "NLG_Data[" + b() + "]";
    }
}
