package com.google.android.libraries.navigation.internal.dl;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f22780a;

    public e(f fVar) {
        this.f22780a = fVar;
    }

    public final void a(com.google.android.libraries.navigation.internal.df.d dVar) {
        com.google.android.libraries.navigation.internal.mz.i.b();
        f fVar = this.f22780a;
        fVar.f22789i = dVar.e();
        fVar.f22785e = dVar.d();
        fVar.f22786f = dVar.c();
        int i7 = fVar.f22787g;
        fVar.f22787g = com.google.android.libraries.navigation.internal.dd.o.a((int) Math.ceil(fVar.f22786f));
        if (fVar.f22786f <= 25.0f) {
            fVar.f22787g = 4;
        }
        fVar.f(true);
        if (i7 != fVar.f22787g) {
            int i8 = fVar.f22787g;
            if (fVar.f22788h) {
                synchronized (fVar.f22783c) {
                    try {
                        Iterator it = fVar.f22784d.keySet().iterator();
                        while (it.hasNext()) {
                            ((h) it.next()).a(i8);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        float f7 = fVar.f22785e;
        if (fVar.f22788h) {
            synchronized (fVar.f22783c) {
                try {
                    Iterator it2 = fVar.f22784d.keySet().iterator();
                    while (it2.hasNext()) {
                        ((h) it2.next()).b(f7, -1000.0f, null, 0, 0, -1.0f, Float.MAX_VALUE);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        fVar.g();
    }
}
