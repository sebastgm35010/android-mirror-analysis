package com.google.android.libraries.navigation.internal.pa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f31005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f31006b = new HashMap();

    public s(aa aaVar) {
        this.f31005a = aaVar;
    }

    public final void a(Object obj, r rVar) {
        Object objF = this.f31005a.f(obj);
        if (objF != null) {
            rVar.a(objF);
            return;
        }
        synchronized (this.f31006b) {
            try {
                Collection arrayList = (Collection) this.f31006b.get(obj);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f31006b.put(obj, arrayList);
                }
                arrayList.add(rVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Object obj, Object obj2) {
        this.f31005a.m(obj, obj2);
        synchronized (this.f31006b) {
            try {
                if (this.f31006b.containsKey(obj)) {
                    Iterator it = ((Collection) this.f31006b.get(obj)).iterator();
                    while (it.hasNext()) {
                        ((r) it.next()).a(obj2);
                    }
                    this.f31006b.remove(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
