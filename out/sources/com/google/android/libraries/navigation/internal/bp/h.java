package com.google.android.libraries.navigation.internal.bp;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.gy;
import com.google.android.libraries.navigation.internal.aef.ha;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.bq.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f20675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Application.ActivityLifecycleCallbacks f20676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentMap f20677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qh.h f20678e;

    public h(Application application, Executor executor, com.google.android.libraries.navigation.internal.qh.h hVar) {
        c cVar = new c(this);
        this.f20676c = cVar;
        this.f20677d = new ConcurrentHashMap();
        this.f20675b = application;
        this.f20674a = executor;
        this.f20678e = hVar;
        application.registerActivityLifecycleCallbacks(cVar);
    }

    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final Drawable a(String str, com.google.android.libraries.navigation.internal.hm.x xVar) {
        com.google.android.libraries.navigation.internal.mu.ah ahVarC = c(str, xVar);
        if (ahVarC == null) {
            return null;
        }
        return ahVarC.a(this.f20675b);
    }

    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final com.google.android.libraries.navigation.internal.mu.ah b(String str, com.google.android.libraries.navigation.internal.bq.a aVar, boolean z6, com.google.android.libraries.navigation.internal.hm.x xVar) {
        String strE = e(str, aVar, z6);
        if (strE == null) {
            return null;
        }
        return c(strE, xVar);
    }

    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final com.google.android.libraries.navigation.internal.mu.ah c(String str, com.google.android.libraries.navigation.internal.hm.x xVar) {
        return d(str, xVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final com.google.android.libraries.navigation.internal.mu.ah d(String str, com.google.android.libraries.navigation.internal.hm.x xVar, com.google.android.libraries.navigation.internal.bq.b bVar) {
        return this.f20678e.b(str, "DIRECTIONS_ICON_MANAGER_IMPL", bVar != null ? new g(this, xVar, bVar) : null).f(xVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final String e(String str, com.google.android.libraries.navigation.internal.bq.a aVar, boolean z6) {
        gy gyVar;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 1) {
            gyVar = gy.SVG_LIGHT;
        } else if (iOrdinal == 2) {
            gyVar = gy.SVG_DARK;
        } else if (iOrdinal == 3) {
            gyVar = gy.SVG_INCIDENT_LIGHT;
        } else if (z6) {
            gyVar = gy.SVG_DARK;
        } else {
            gyVar = gy.SVG_LIGHT;
        }
        ha haVar = (ha) this.f20677d.get(new com.google.android.libraries.navigation.internal.ya.ao(str, gyVar));
        if (haVar == null) {
            return null;
        }
        return haVar.f17063e;
    }

    public final void f(Collection collection) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DirectionsIconManagerImpl.registerIcons()");
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ha haVar = (ha) it.next();
                int i7 = haVar.f17060b;
                if ((i7 & 1) != 0 && (i7 & 2) != 0 && (i7 & 4) != 0) {
                    ConcurrentMap concurrentMap = this.f20677d;
                    String str = haVar.f17061c;
                    gy gyVarB = gy.b(haVar.f17062d);
                    if (gyVarB == null) {
                        gyVarB = gy.PIXEL_15;
                    }
                    concurrentMap.put(new com.google.android.libraries.navigation.internal.ya.ao(str, gyVarB), haVar);
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final Drawable g(String str, com.google.android.libraries.navigation.internal.bq.a aVar, boolean z6, com.google.android.libraries.navigation.internal.bu.u uVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DirectionsIconManagerImpl.createDrawable");
        try {
            String strE = e(str, aVar, z6);
            Drawable drawableA = null;
            if (strE != null) {
                com.google.android.libraries.navigation.internal.mu.ah ahVarF = this.f20678e.b(strE, "DIRECTIONS_ICON_MANAGER_IMPL", uVar != null ? new e(this, uVar) : null).f(com.google.android.libraries.navigation.internal.hm.x.f26013c);
                if (ahVarF != null) {
                    drawableA = ahVarF.a(this.f20675b);
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return drawableA;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.bq.d
    public final void h(Collection collection) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DirectionsIconManagerImpl.requestIconsByUrls");
        try {
            if (!collection.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    hashSet.add(this.f20678e.b((String) it.next(), "DIRECTIONS_ICON_MANAGER_IMPL", null));
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
