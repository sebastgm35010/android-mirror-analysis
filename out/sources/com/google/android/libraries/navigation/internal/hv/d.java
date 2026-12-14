package com.google.android.libraries.navigation.internal.hv;

import android.app.Application;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.eq;
import com.google.android.libraries.navigation.internal.aef.es;
import com.google.android.libraries.navigation.internal.gk.j;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aff.a f26060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f26061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public er f26062c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Application f26063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f26064e;

    public d(Application application, final com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        c cVar = new c(this);
        this.f26064e = cVar;
        this.f26063d = application;
        Objects.requireNonNull(dVar);
        this.f26060a = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.hv.a
            @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
            public final Object a() {
                return dVar.J();
            }
        };
        fv fvVar = new fv();
        fvVar.b(j.class, new e(j.class, cVar, ap.DANGEROUS_PUBLISHER_THREAD));
        eVar.c(cVar, fvVar.a());
    }

    final synchronized List a() {
        try {
            if (this.f26061b == null) {
                es esVar = (es) this.f26060a.a();
                em emVar = new em();
                for (eq eqVar : esVar.f16833b) {
                    int i7 = eqVar.f16828b;
                    b bVar = null;
                    if ((i7 & 1) != 0) {
                        int i8 = eqVar.f16829c;
                        if ((i7 & 2) != 0) {
                            com.google.android.libraries.navigation.internal.acr.f fVar = eqVar.f16830d;
                            if (fVar == null) {
                                fVar = com.google.android.libraries.navigation.internal.acr.f.f14605a;
                            }
                            bVar = new b(i8, com.google.android.libraries.navigation.internal.hs.a.a(fVar));
                        }
                    }
                    if (bVar != null) {
                        emVar.h(bVar);
                    }
                }
                this.f26061b = emVar.g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f26061b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List b() {
        List<ResolveInfo> listQueryIntentActivities;
        if (this.f26062c == null) {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("getSupportedCapabilityIds");
            try {
                List listA = a();
                Application application = this.f26063d;
                em emVar = new em();
                nk it = ((er) listA).iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    Intent intent = bVar.f26058b;
                    PackageManager packageManager = application.getPackageManager();
                    if (packageManager != null && (listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        emVar.h(Integer.valueOf(bVar.f26057a));
                    }
                }
                this.f26062c = emVar.g();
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
        return this.f26062c;
    }
}
