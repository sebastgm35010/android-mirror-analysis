package com.google.android.libraries.navigation.internal.xt;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
final class i extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        com.google.android.libraries.navigation.internal.wy.c.c();
        ae aeVar = new ae();
        Thread threadCurrentThread = Thread.currentThread();
        WeakHashMap weakHashMap = j.f39377c;
        synchronized (weakHashMap) {
            weakHashMap.put(threadCurrentThread, aeVar);
        }
        return aeVar;
    }
}
