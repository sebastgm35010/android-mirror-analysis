package com.google.android.libraries.navigation.internal.yg;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ae f40318a = new y();

    public static ae g(n nVar, n nVar2) {
        int iB = nVar2.b();
        if (iB == 0) {
            return f40318a;
        }
        return iB <= 28 ? new ac(nVar, nVar2) : new ad(nVar, nVar2);
    }

    public abstract int a();

    public abstract Object b(com.google.android.libraries.navigation.internal.ye.ac acVar);

    public abstract Set c();

    public abstract void d(u uVar, Object obj);
}
