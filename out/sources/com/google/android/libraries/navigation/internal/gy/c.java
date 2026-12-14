package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
final class c implements com.google.android.libraries.navigation.internal.gh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f25514a;

    public c(d dVar) {
        this.f25514a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.a
    public final void a() {
        by byVar;
        d dVar = this.f25514a;
        com.google.android.libraries.navigation.internal.gt.b bVarB = dVar.b();
        synchronized (dVar) {
            byVar = null;
            if (bVarB != null) {
                try {
                    by byVar2 = this.f25514a.f25515a;
                    if (byVar2 != null) {
                        byVar = byVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (byVar != null) {
            byVar.d(bVarB);
        }
    }
}
