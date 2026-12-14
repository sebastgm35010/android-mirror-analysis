package com.google.android.libraries.navigation.internal.mi;

import android.content.Context;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.kq.aq;
import com.google.android.libraries.navigation.internal.ku.aj;
import com.google.android.libraries.navigation.internal.mf.e;
import com.google.android.libraries.navigation.internal.mf.g;
import com.google.android.libraries.navigation.internal.mf.h;
import com.google.android.libraries.navigation.internal.mf.k;
import com.google.android.libraries.navigation.internal.mf.l;
import com.google.android.libraries.navigation.internal.mh.d;
import com.google.android.libraries.navigation.internal.wp.ag;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f28705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f28706b;

    public b(Context context, l lVar) {
        Context context2;
        ar.q(context);
        Context applicationContext = context.getApplicationContext();
        c cVar = new c();
        com.google.android.libraries.navigation.internal.mf.a aVar = new com.google.android.libraries.navigation.internal.mf.a();
        aVar.a();
        if (applicationContext == null) {
            throw new NullPointerException("Null context");
        }
        aVar.f28676a = applicationContext;
        aVar.f28678c = an.i(cVar);
        aVar.a();
        if (aVar.f28680e == 1 && (context2 = aVar.f28676a) != null) {
            this.f28705a = new com.google.android.libraries.navigation.internal.mf.b(context2, aVar.f28677b, aVar.f28678c, aVar.f28679d);
            this.f28706b = lVar;
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (aVar.f28676a == null) {
            sb.append(" context");
        }
        if (aVar.f28680e == 0) {
            sb.append(" googlerOverridesCheckbox");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[Catch: all -> 0x0050, DONT_GENERATE, TryCatch #0 {all -> 0x0050, blocks: (B:8:0x0022, B:10:0x0026, B:12:0x0034, B:14:0x0040, B:16:0x004e, B:20:0x0052, B:21:0x0055), top: B:44:0x0022 }] */
    @Override // com.google.android.libraries.navigation.internal.kq.aq
    public final boolean a(x xVar) {
        xVar.B();
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new NetworkOnMainThreadException();
        }
        e eVar = this.f28705a;
        a aVar = h.f28686a;
        boolean z6 = d.f28701a;
        Context context = ((com.google.android.libraries.navigation.internal.mf.b) eVar).f28681a;
        if (!z6) {
            synchronized (d.f28702b) {
                try {
                    if (!d.f28701a) {
                        d.f28701a = true;
                        com.google.android.libraries.navigation.internal.wp.x.e(context);
                        ag.f(context);
                        if (!g.a(context)) {
                            if (!com.google.android.libraries.navigation.internal.aen.a.f18203a.a().b() || aj.a(context).c(context.getPackageName())) {
                                d.a(eVar, aVar);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.google.android.libraries.navigation.internal.aen.a aVar2 = com.google.android.libraries.navigation.internal.aen.a.f18203a;
        if (aVar2.a().a() && k.f28689a == null) {
            synchronized (k.class) {
                try {
                    if (k.f28689a == null) {
                        k.f28689a = new k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        com.google.android.libraries.navigation.internal.aen.d.f18208a.a();
        aVar2.a().c();
        return true;
    }

    public final String toString() {
        return "CollectionBasisLogVerifier{collectionBasisContext=" + this.f28705a + ", basis=" + this.f28706b + "}";
    }
}
