package com.google.android.libraries.navigation.internal.pf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f31721a = new ArrayList();

    final synchronized void a() {
        try {
            Iterator it = this.f31721a.iterator();
            while (it.hasNext()) {
                ((ai) it.next()).D(128);
            }
            this.f31721a = new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    final synchronized void b(ee eeVar) {
        a();
        Iterator it = com.google.android.libraries.navigation.internal.yc.da.a(((v) eeVar).f31857b, com.google.android.libraries.navigation.internal.yc.da.c(((v) eeVar).f31858c).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.dr
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ef) obj).a();
            }
        })).iterator();
        while (it.hasNext()) {
            ?? C = ((ea) it.next()).c().c();
            C.C(128);
            this.f31721a.add(C);
        }
    }
}
