package com.google.android.libraries.navigation.internal.aaf;

import android.view.View;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cf extends com.google.android.libraries.navigation.internal.lq.bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fc f6395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ec f6396b;

    public cf(fc fcVar, ec ecVar) {
        this.f6395a = fcVar;
        this.f6396b = ecVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.bt
    public final void a() {
        com.google.android.libraries.navigation.internal.aad.ah.a().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ce
            @Override // java.lang.Runnable
            public final void run() {
                cf cfVar = this.f6394a;
                List listD = cfVar.f6396b.f().d();
                Map map = cfVar.f6395a.f6667d;
                for (ew ewVar : map.keySet()) {
                    if (listD.contains(ewVar)) {
                        ((View) map.get(ewVar)).setVisibility(0);
                    } else {
                        ((View) map.get(ewVar)).setVisibility(4);
                    }
                }
            }
        });
    }
}
