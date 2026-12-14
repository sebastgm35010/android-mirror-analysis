package com.google.android.libraries.navigation.internal.jj;

import com.google.android.libraries.navigation.internal.abd.dg;
import com.google.android.libraries.navigation.internal.abd.dh;
import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.n;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.hl.u;
import com.google.android.libraries.navigation.internal.hl.v;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f26861a = new n("gm3_typography_client_param_enabled", y.f25881c);

    public b(final com.google.android.libraries.navigation.internal.aei.a aVar, final d dVar, v vVar, Executor executor) {
        vVar.d(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jj.a
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.aei.a aVar2 = aVar;
                n nVar = b.f26861a;
                dg dgVar = ((dh) aVar2.a()).f10194b;
                if (dgVar == null) {
                    dgVar = dg.f10188a;
                }
                dVar.n(nVar, dgVar.f10190b);
            }
        }, executor, u.ON_STARTUP_FULLY_COMPLETE);
    }
}
