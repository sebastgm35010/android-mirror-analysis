package com.google.android.libraries.navigation.internal.ye;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f40302a = new ConcurrentHashMap();

    protected w() {
    }

    protected abstract Object a();

    public final Object b(u uVar, com.google.android.libraries.navigation.internal.yg.n nVar) {
        Object obj = this.f40302a.get(uVar);
        if (obj != null) {
            return obj;
        }
        Object objA = a();
        Object objPutIfAbsent = this.f40302a.putIfAbsent(uVar, objA);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int i7 = ((p) nVar).f40285b;
        v vVar = null;
        for (int i8 = 0; i8 < i7; i8++) {
            if (o.f40280f.equals(nVar.c(i8))) {
                Object objE = nVar.e(i8);
                if (objE instanceof aa) {
                    if (vVar == null) {
                        vVar = new v(this, uVar);
                    }
                    ((aa) objE).a();
                }
            }
        }
        return objA;
    }
}
